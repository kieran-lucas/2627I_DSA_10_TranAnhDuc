from itertools import product
from random import Random


def main():
    vocabulary = ["t" + "".join(suffix) for suffix in product("abcdefghijklmnop", repeat=3)]
    random = Random(2627)
    for _ in range(10_000):
        words = []
        for _ in range(25):
            sample = random.random()
            index = int(len(vocabulary) * sample * sample)
            words.append(vocabulary[index])
        print(" ".join(words))


if __name__ == "__main__":
    main()
