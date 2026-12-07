
def estMajuscule(lettre):
    '''vérifie si une lettre est une majuscule ou une minuscule'''
    assert isinstance(lettre, str) and len(lettre) == 1 and lettre.isalpha ;'Le type doit être de type caractère'
    return ord(lettre) & 32 == 0


def nbBitsV1(n:int) -> int:
    cpt = 0
    masque = 1
    for i in range(n.bit_length()):
        if (n & masque) != 0:
            cpt = cpt + 1
        masque = masque << 1
    return cpt;


def nbBitsV2(n:int):
    assert n>=0, "n doit être positif"
    cpt = 0
    m1 = 1
    m2 = (1 << n.bit_length()) - 1  # Tous les bits à 1 sur la zone
    while (n & m2) != 0:
        if (n & m1) != 0:
            cpt = cpt + 1
        m1 = m1 << 1
        m2 = m2 << 1
    return cpt

if __name__ == "__main__":
    print(estMajuscule('B'))
    print(estMajuscule('b'))
    print(nbBitsV2(22))
    print(nbBitsV2(28))
    print((-22).bit_length())
