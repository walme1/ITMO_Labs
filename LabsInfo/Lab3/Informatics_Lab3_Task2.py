#Author = Kuskildin Ramir Railevich
#Group = P3118
#Date = 29.10.2026
import re
def function(x):
    return 5 * x**3 - 13

tests = [
    ('٠١٢٣٤٥٦٧٨٩', '-13'),
    ('Температура: -1, -2, 3.',
     'Температура: -18, -53, 122.'),
    ('В группе 10 студентов.',
     'В группе 4987 студентов.'),
    ('Код 007, значение 02.',
     'Код 1702, значение 27.'),
    ('Чисел нет: текст!', 'Чисел нет: текст!')
]

for text, x in tests:
    parts = re.split(r'(-?\d+)', text)
    res = ''
    for i in parts:
        if re.fullmatch(r'-?\d+', i):
            i = str(function(int(i)))
        res += i
    print('Ввод:', text)
    print('Результат:', res)
    if res == x:
        print('Тест пройден')
    else:
        print('Тест не пройден. Ожидалось:', x)
    print()

print(('٠١٢٣٤٥٦٧٨٩'.isdecimal()))

"^[0-9]"
"[^0-9]"

"\w"
"[\w]"

"."
"[.]"
"\."

"()"
"(?:nji)"