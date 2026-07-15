#!/usr/bin/env python3
"""Deterministic, dependency-free pixel-art generator for Potion Belt."""
from pathlib import Path
import struct
import zlib


class Canvas:
    def __init__(self, width, height, color=0):
        self.width, self.height = width, height
        self.pixels = [color] * (width * height)

    def pixel(self, x, y, color):
        if 0 <= x < self.width and 0 <= y < self.height:
            self.pixels[y * self.width + x] = color

    def fill(self, x, y, width, height, color):
        for py in range(max(0, y), min(self.height, y + height)):
            start = py * self.width
            for px in range(max(0, x), min(self.width, x + width)):
                self.pixels[start + px] = color

    def line(self, x0, y0, x1, y1, color):
        dx, sx = abs(x1 - x0), 1 if x0 < x1 else -1
        dy, sy = -abs(y1 - y0), 1 if y0 < y1 else -1
        error = dx + dy
        while True:
            self.pixel(x0, y0, color)
            if x0 == x1 and y0 == y1:
                break
            twice = error * 2
            if twice >= dy:
                error += dy
                x0 += sx
            if twice <= dx:
                error += dx
                y0 += sy

    def frame(self, x, y, width, height, outer, light, dark, center):
        self.fill(x, y, width, height, outer)
        self.fill(x + 1, y + 1, width - 2, height - 2, dark)
        self.fill(x + 1, y + 1, width - 3, 1, light)
        self.fill(x + 1, y + 1, 1, height - 3, light)
        self.fill(x + 2, y + 2, width - 4, height - 4, center)

    def save(self, path):
        rows = bytearray()
        for y in range(self.height):
            rows.append(0)
            for value in self.pixels[y * self.width:(y + 1) * self.width]:
                rows.extend(((value >> 16) & 255, (value >> 8) & 255, value & 255, (value >> 24) & 255))

        def chunk(kind, data):
            return struct.pack(">I", len(data)) + kind + data + struct.pack(">I", zlib.crc32(kind + data) & 0xFFFFFFFF)

        data = b"\x89PNG\r\n\x1a\n"
        data += chunk(b"IHDR", struct.pack(">IIBBBBB", self.width, self.height, 8, 6, 0, 0, 0))
        data += chunk(b"IDAT", zlib.compress(bytes(rows), 9)) + chunk(b"IEND", b"")
        path = Path(path)
        path.parent.mkdir(parents=True, exist_ok=True)
        path.write_bytes(data)


def slot(c, x, y):
    c.frame(x - 1, y - 1, 18, 18, 0xFF170F16, 0xFFB78C4F, 0xFF4A3025, 0xFF211D25)
    c.pixel(x, y, 0xFFE1BD72)
    c.pixel(x + 15, y + 15, 0xFF120C11)


def gui(path):
    c = Canvas(256, 256)
    c.fill(2, 2, 234, 194, 0xFF141116)
    c.frame(3, 3, 232, 192, 0xFF09070A, 0xFF8F6B3B, 0xFF32211C, 0xFF19151A)
    c.fill(9, 8, 220, 15, 0xFF211B20)
    c.fill(10, 9, 218, 1, 0xFF5E4935)
    c.fill(10, 22, 218, 1, 0xFF09070A)
    for x in (10, 225):
        c.fill(x, 10, 3, 11, 0xFF76522E)
        c.pixel(x + 1, 11, 0xFFD0A95C)
        c.pixel(x + 1, 19, 0xFF3B2419)

    c.frame(8, 28, 222, 66, 0xFF080609, 0xFF7D613D, 0xFF2B1B19, 0xFF28232A)
    c.fill(13, 33, 55, 55, 0xFF17141A)
    c.fill(14, 34, 53, 1, 0xFF3E343C)
    c.fill(78, 32, 146, 57, 0xFFBBA275)
    c.fill(80, 34, 142, 53, 0xFF322B31)
    c.fill(82, 36, 138, 49, 0xFF17151C)
    for y in range(38, 84, 4):
        c.pixel(83, y, 0xFF6E5139)
        c.pixel(218, y + 1, 0xFF7D603F)
    c.pixel(24, 48, 0xFF8F4BB7)
    c.pixel(25, 47, 0xFFC786EC)
    c.line(21, 57, 27, 45, 0xFF5A2F78)
    c.line(27, 45, 43, 45, 0xFF5A2F78)
    c.line(43, 45, 49, 57, 0xFF5A2F78)
    c.line(21, 70, 49, 70, 0xFF5A2F78)
    slot(c, 32, 52)
    c.fill(55, 58, 27, 5, 0xFF382B2B)
    c.fill(60, 59, 19, 3, 0xFFB18A50)
    for i in range(8):
        c.fill(78 + i, 55 + i // 2, 1, 11 - i, 0xFFB18A50)
    c.pixel(58, 60, 0xFFFFD782)
    for i in range(5):
        slot(c, 95 + i * 18, 52)

    c.frame(30, 108, 177, 82, 0xFF080609, 0xFF705337, 0xFF2C1C1A, 0xFF171419)
    c.fill(34, 112, 169, 74, 0xFF211C21)
    c.fill(35, 113, 167, 1, 0xFF443740)
    for row in range(3):
        for col in range(9):
            slot(c, 38 + col * 18, 116 + row * 18)
    c.fill(35, 168, 167, 2, 0xFF0C090D)
    c.fill(35, 170, 167, 1, 0xFF6B5034)
    for col in range(9):
        slot(c, 38 + col * 18, 174)
    for x, y in ((4, 4), (231, 4), (4, 191), (231, 191)):
        c.pixel(x, y, 0xFFD2A85D)
        c.pixel(x + 1, y, 0xFF5B3A25)
    c.fill(211, 108, 18, 50, 0xFF2A2022)
    c.line(216, 116, 224, 124, 0xFF6E4C2D)
    c.line(224, 124, 216, 132, 0xFF6E4C2D)
    c.line(216, 132, 224, 140, 0xFF6E4C2D)
    c.line(224, 140, 216, 148, 0xFF6E4C2D)
    c.save(path)


def vial(c, x, y, liquid, shine):
    c.fill(x, y, 3, 4, 0xFF25222A)
    c.pixel(x + 1, y, 0xFFCABDA4)
    c.fill(x, y + 2, 3, 2, liquid)
    c.pixel(x, y + 2, shine)


def belts(directory):
    c = Canvas(16, 16)
    c.fill(1, 5, 14, 6, 0xFF2A140D); c.fill(2, 4, 12, 1, 0xFF70401F)
    c.fill(2, 6, 12, 4, 0xFF8B4D24); c.fill(2, 6, 12, 1, 0xFFC07836)
    c.pixel(1, 7, 0xFFB16A2E); c.pixel(14, 8, 0xFF432012)
    c.fill(6, 4, 4, 8, 0xFF3B2115); c.fill(6, 5, 4, 5, 0xFFD19B46)
    c.fill(7, 6, 2, 3, 0xFF1D1412); c.pixel(7, 6, 0xFFFFD276)
    c.fill(2, 9, 3, 4, 0xFF4B2615); c.fill(11, 9, 3, 4, 0xFF4B2615)
    c.pixel(3, 10, 0xFFB4662A); c.pixel(12, 10, 0xFFB4662A)
    c.save(directory / "alchemists_belt.png")

    c = Canvas(16, 16)
    c.fill(1, 5, 14, 6, 0xFF171619); c.fill(2, 4, 12, 1, 0xFF67616A)
    c.fill(2, 6, 12, 4, 0xFF423641); c.fill(2, 6, 12, 1, 0xFF8E7785)
    c.fill(6, 4, 4, 8, 0xFF231B24); c.fill(6, 5, 4, 5, 0xFFC6B16B)
    c.fill(7, 6, 2, 3, 0xFF271C29); c.pixel(7, 6, 0xFFFFE395)
    vial(c, 2, 9, 0xFF35B8C7, 0xFFB4FBFF); vial(c, 11, 9, 0xFF844BC0, 0xFFE3B0FF)
    c.pixel(1, 7, 0xFFC1B1BC); c.pixel(14, 8, 0xFF50434D)
    c.save(directory / "master_alchemists_belt.png")

    c = Canvas(16, 16)
    c.fill(0, 5, 16, 6, 0xFF140F1A); c.fill(1, 4, 14, 1, 0xFF8B5A29)
    c.fill(1, 6, 14, 4, 0xFF402743); c.fill(1, 6, 14, 1, 0xFF9A4A86)
    c.fill(6, 3, 4, 9, 0xFF241627); c.fill(6, 4, 4, 6, 0xFFE0AD45)
    c.fill(7, 5, 2, 4, 0xFF3B163C); c.pixel(7, 5, 0xFFFFFFA6); c.pixel(8, 8, 0xFFB44AD2)
    vial(c, 1, 9, 0xFF30C7C2, 0xFFB3FFF2); vial(c, 4, 9, 0xFFBD3D78, 0xFFFFBAD4)
    vial(c, 10, 9, 0xFF6949D9, 0xFFD5C5FF); vial(c, 13, 9, 0xFFE58B2B, 0xFFFFE196)
    c.pixel(0, 7, 0xFFE3B85C); c.pixel(15, 7, 0xFFE3B85C)
    c.save(directory / "grandmaster_alchemists_belt.png")


def block_textures(directory):
    c = Canvas(16, 16, 0xFF684127)
    for y in range(0, 16, 4):
        c.fill(0, y, 16, 1, 0xFF2C1A16); c.pixel((y * 3) % 15, y + 1, 0xFFA06A36)
    c.line(3, 1, 3, 3, 0xFF8C5A31); c.line(11, 5, 11, 7, 0xFF3C241B)
    c.save(directory / "advanced_alchemy_bench_wood.png")

    c = Canvas(16, 16, 0xFF35231F)
    for x in range(0, 16, 5): c.fill(x, 0, 1, 16, 0xFF1A1112)
    for y in range(2, 16, 5): c.fill(0, y, 16, 1, 0xFF523229)
    c.line(1, 0, 14, 13, 0xFF67402F)
    c.save(directory / "advanced_alchemy_bench_dark_wood.png")

    c = Canvas(16, 16, 0xFF5B483A)
    c.fill(0, 0, 16, 2, 0xFFD0A65E); c.fill(0, 14, 16, 2, 0xFF24191A)
    for i in range(2, 14, 4): c.pixel(i, 4, 0xFFF1D081); c.pixel(i + 1, 10, 0xFF2D2425)
    c.save(directory / "advanced_alchemy_bench_metal.png")

    c = Canvas(16, 16, 0xFFD7C58D)
    c.fill(0, 0, 16, 1, 0xFFFFEDB2); c.fill(0, 15, 16, 1, 0xFF80694A)
    for y in range(3, 14, 3): c.fill(3, y, 10 - y // 3, 1, 0xFF8C7657)
    c.pixel(1, 2, 0xFFFFF2B8); c.pixel(13, 12, 0xFFB19B6D)
    c.save(directory / "advanced_alchemy_bench_page.png")

    c = Canvas(16, 16, 0xFF19131F)
    c.fill(0, 0, 16, 1, 0xFF8E653D); c.fill(0, 15, 16, 1, 0xFF2D182B)
    c.line(8, 2, 3, 11, 0xFFB557D5); c.line(3, 11, 13, 11, 0xFF743392); c.line(13, 11, 8, 2, 0xFFB557D5)
    c.fill(6, 7, 5, 2, 0xFF6B2B87); c.pixel(8, 5, 0xFFFFB8FF); c.pixel(8, 8, 0xFFE782FF)
    c.save(directory / "advanced_alchemy_bench_rune.png")

    c = Canvas(16, 16, 0xFF33263B)
    c.fill(1, 1, 14, 4, 0xFF5F4D6C); c.fill(1, 7, 14, 8, 0xFF6A257D)
    c.fill(2, 8, 12, 2, 0xFFD65BE6); c.line(3, 2, 3, 13, 0xFFDFB9E8)
    c.pixel(4, 4, 0xFFFFFFFF); c.pixel(11, 12, 0xFF321339)
    c.save(directory / "advanced_alchemy_bench_glass.png")


def main():
    root = Path(__file__).resolve().parents[1]
    assets = root / "src/main/resources/assets/potionbelt/textures"
    gui(assets / "gui/advanced_alchemy_bench.png")
    belts(assets / "item")
    block_textures(assets / "block")


if __name__ == "__main__":
    main()
