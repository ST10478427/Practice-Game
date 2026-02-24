import pygame
import sys
pygame.init()

class character:
    def __init__(self, name, health, damage, range, alive=True):
        self.name = name
        self.health = health
        self.damage = damage
        self.range = range
        self.alive = alive

enemies = [
    character("john", 10, 2, 1, alive=True),
    character("steve", 10, 4, 1, alive=True),
    character("harry", 10, 7, 1, alive=True)
]
player = character("player", 20, 5, 1, alive=True)

for obj in enemies:
    print(f"Name: {obj.name}, Health: {obj.health}, Damage: {obj.damage}, Range: {obj.range}")

def fight(character1, character2):
    character1.health -= character2.damage
    character2.health -= character1.damage
    if character1.health <= 0:
        character1.alive = False    
    if character2.health <= 0:
        character2.alive = False

# Tile properties dictionary
TILE_PROPERTIES = {
    "wall": {"passable": False, "symbol": "=", "color": (0, 0, 0)},
    "ground": {"passable": True, "symbol": "#", "color": (0, 0, 0)},
    "enemy": {"passable": False, "symbol": "$", "color": (0, 0, 0)},
}

grid = [["ground" for _ in range(32)] for _ in range(32)]

for i in range(10, 14):
    grid[10][i] = "wall"

WINDOW_WIDTH, WINDOW_HEIGHT = 1200, 900
screen = pygame.display.set_mode((WINDOW_WIDTH, WINDOW_HEIGHT))
pygame.display.set_caption("Tile Grid")

font = pygame.font.Font(None, 36)
WHITE = (255, 255, 255)
RED = (200, 30, 30)

tile_size = 30
playerx = 1
playery = 1
button_pressed = 0

running = True
clock = pygame.time.Clock()
while running:
    clock.tick(60)
    for event in pygame.event.get():
        if event.type == pygame.QUIT:
            running = False

    if event.type != pygame.KEYDOWN:
        button_pressed +=1
    
    screen.fill(WHITE)

    if button_pressed > 5:
        keys = pygame.key.get_pressed()
        if keys[pygame.K_UP] and playery > 0 and TILE_PROPERTIES[grid[playery - 1][playerx]]["passable"]:
            playery -= 1
        if keys[pygame.K_DOWN] and playery < len(grid) - 1 and TILE_PROPERTIES[grid[playery + 1][playerx]]["passable"]:
            playery += 1
        if keys[pygame.K_LEFT] and playerx > 0 and TILE_PROPERTIES[grid[playery][playerx - 1]]["passable"]:
            playerx -= 1
        if keys[pygame.K_RIGHT] and playerx < len(grid[0]) - 1 and TILE_PROPERTIES[grid[playery][playerx + 1]]["passable"]:
            playerx += 1

    if event.type == pygame.KEYDOWN:
        button_pressed = 0

    for i, row in enumerate(grid):
        for j, tile_type in enumerate(row):
            if i == playery and j == playerx:
                text = font.render("@", True, RED)
            else:
                symbol = TILE_PROPERTIES[tile_type]["symbol"]
                color = TILE_PROPERTIES[tile_type]["color"]
                text = font.render(symbol, True, color)
            
            screen.blit(text, (j * tile_size, i * tile_size))

    pygame.display.flip()

pygame.quit()
sys.exit()
