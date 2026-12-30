"""Рисует текстуру кристального голема (только стандартная библиотека). Запускается при сборке."""
import random, struct, zlib
from pathlib import Path
# имя: (родитель, pivot, (x,y,z), (dx,dy,dz), (u,v), поворот xyz, материал)
PARTS = {
 'torso':     (None,(0,8,0),(-8,-14,-5),(16,14,10),(0,0),(0,0,0),'rock'),
 'waist':     (None,(0,8,0),(-5,0,-3),(10,4,6),(0,26),(0,0,0),'rock'),
 'head':      (None,(0,-6,-1),(-4,-8,-4),(8,8,8),(0,38),(0,0,0),'rock'),
 'left_leg':  (None,(4,12,0),(-3,0,-3),(6,12,6),(0,56),(0,0,0),'rock'),
 'right_leg': (None,(-4,12,0),(-3,0,-3),(6,12,6),(24,56),(0,0,0),'rock'),
 'left_arm':  (None,(11,-3,0),(-3,-3,-3),(6,22,6),(56,0),(0,0,0),'rock'),
 'right_arm': (None,(-11,-3,0),(-3,-3,-3),(6,22,6),(80,0),(0,0,0),'rock'),
 'spike_left':  ('torso',(5,-12,3),(-2,-12,-2),(4,12,4),(56,32),(-0.5,0,0.45),'crystal'),
 'spike_right': ('torso',(-5,-13,3),(-2,-10,-2),(4,10,4),(72,32),(-0.35,0,-0.55),'crystal'),
 'spike_back':  ('torso',(0,-7,4),(-1,-9,-1),(3,9,3),(88,32),(-0.9,0,0),'crystal'),
 'crest':       ('head',(0,-8,0),(-1,-5,-1),(2,5,2),(104,32),(0,0,0),'crystal'),
 'shard_left':  ('left_arm',(2,-2,0),(-1,-6,-1),(3,6,3),(104,40),(0,0,0.7),'crystal'),
 'shard_right': ('right_arm',(-2,-2,0),(-1,-6,-1),(3,6,3),(116,40),(0,0,-0.7),'crystal'),
}
SIZE = 128

def faces(u,v,dx,dy,dz):
    return {'top':(u+dz,v,dx,dz),'bottom':(u+dz+dx,v,dx,dz),'west':(u,v+dz,dz,dy),
            'front':(u+dz,v+dz,dx,dy),'east':(u+dz+dx,v+dz,dz,dy),'back':(u+2*dz+dx,v+dz,dx,dy)}

def paint():
    r = random.Random(7)
    base = [[(0,0,0,0)]*SIZE for _ in range(SIZE)]
    glow = [[(0,0,0,0)]*SIZE for _ in range(SIZE)]
    def put(x,y,c,g=None):
        base[y][x] = (*c,255)
        glow[y][x] = (*g,255) if g else (0,0,0,0)
    for name,(_,_,_,(dx,dy,dz),(u,v),_,mat) in PARTS.items():
        for face,(fx,fy,w,h) in faces(u,v,dx,dy,dz).items():
            for j in range(h):
                for i in range(w):
                    edge = i in (0,w-1) or j in (0,h-1)
                    if mat == 'rock':
                        s = r.randint(-9,9) - (14 if edge else 0)
                        c = (74+s, 70+s, 88+s)
                        if r.random() < 0.05: c = (150+s,146+s,160+s)
                        put(fx+i, fy+j, c)
                    else:
                        t = 1 - j/max(1,h-1)
                        s = r.randint(-12,12) + (35 if i == 1 else 0)
                        c = tuple(max(0,min(255,int(a+(b-a)*t)+s)) for a,b in zip((96,52,150),(214,160,255)))
                        put(fx+i, fy+j, c, tuple(int(q*0.75) for q in c))
            if mat == 'rock' and face in ('front','back','west','east') and h > 6:   # фиолетовые жилы
                x = r.randrange(1,w-1)
                for j in range(2,h-2):
                    x = max(1,min(w-2,x+r.choice((-1,0,0,1))))
                    if r.random() < 0.75: put(fx+x, fy+j, (150,90,215), (130,70,200))
    fx,fy,_,_ = faces(0,38,8,8,8)['front']                       # глаза и брови
    for ex in (1,5):
        for i in range(2):
            put(fx+ex+i, fy+4, (150,245,255), (150,245,255))
            put(fx+ex+i, fy+3, (34,30,44))
    fx,fy,_,_ = faces(0,0,16,14,10)['front']                     # светящееся ядро в груди
    for j in range(-4,5):
        for i in range(-4,5):
            d = abs(i+0.5)+abs(j)
            if d <= 4.5:
                c = (255,225,255) if d < 2 else (222,120,240) if d < 3.6 else (120,50,160)
                put(fx+8+i, fy+6+j, c, c if d < 3.6 else None)
    return base, glow

def save(path, img):
    raw = b''.join(b'\0' + bytes(c for px in row for c in px) for row in img)
    def chunk(t,d): return struct.pack('>I',len(d))+t+d+struct.pack('>I',zlib.crc32(t+d)&0xffffffff)
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_bytes(b'\x89PNG\r\n\x1a\n' + chunk(b'IHDR',struct.pack('>IIBBBBB',SIZE,SIZE,8,6,0,0,0))
                     + chunk(b'IDAT',zlib.compress(raw,9)) + chunk(b'IEND',b''))

if __name__ == '__main__':
    out = Path(__file__).parent.parent/'src/main/resources/assets/nether_reborn_mobs/textures/entity'
    base, glow = paint()
    save(out/'crystal_golem.png', base); save(out/'crystal_golem_glow.png', glow)
