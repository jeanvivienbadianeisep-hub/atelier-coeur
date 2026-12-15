package sn.isep.billetterie;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CalculTarifTest {

    private final CalculTarif calcul = new CalculTarif();

    @Test
    void un_adulte_en_zone_1_paie_200_francs() {
        // Arrange : le calculateur est prêt (champ ci-dessus)
        // Act
        int prix = calcul.prix(1, 30, false);
        // Assert
        assertThat(prix).isEqualTo(200);    
    }

    @Test
    void un_adulte_en_zone_1_paie_600_francs() {
        // Arrange : le calculateur est prêt (champ ci-dessus)
        // Act
        int prix = calcul.prix(1, 30, false);
        // Assert
        assertThat(prix).isEqualTo(600);
    }
    @Test
    void un_adulte_en_zone_9_paie_1800_francs() {
        // Arrange : le calculateur est prêt (champ ci-dessus)
        // Act
        int prix = calcul.prix(9, 30, false);
        // Assert
        assertThat(prix).isEqualTo(1800);
    }
    @Test
    void un_etudiant_en_zone_2_paie_400_francs() {
        // Arrange : le calculateur est prêt (champ ci-dessus)
        // Act
        int prix = calcul.prix(2, 20, true);
        // Assert
        assertThat(prix).isEqualTo(400);
    }
    @Test
void test2() {
int x = calcul.prix(3, 70, false);
int y = calcul.prix(1, 5, false);
if (y != 0) {
assertThat(x).isEqualTo(600 / 2);
assertThat(y).isPositive();
}
}
    @Test
    void un_adulte_en_zone_3_paie_300_francs() {
        // Arrange : le calculateur est prêt (champ ci-dessus)
        // Act
        int prix = calcul.prix(3, 70, false);
        // Assert
        assertThat(prix).isEqualTo(300);
    }
    @Test
    void un_enfant_en_zone_3_paie() {
        // Arrange : le calculateur est prêt (champ ci-dessus)
        // Act
        int prix = calcul.prix(1, 5, false);
        // Assert
        assertThat(prix).isPositive();
    }

    // TODO chapitre 2 : un test par ligne du tableau des tarifs.
    // TODO chapitre 3 : paramétrer les limites (4 et 5 ans, 59 et 60 ans) et les refus.
}
