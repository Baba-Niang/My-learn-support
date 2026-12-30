package sn.isep.billetterie;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.params.provider.Arguments.arguments;

class PlusLongueFileTest {

    static List<Arguments> guichets() {
        return List.of(
            arguments("une seule file", List.of(7), 7),
            arguments("la plus longue au début", List.of(9, 2, 4), 9),
            arguments("la plus longue à la fin", List.of(2, 4, 9), 9),
            arguments("deux files égales", List.of(5, 5), 5)
        );
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("guichets")
    void on_trouve_la_plus_longue(String cas, List<Integer> files, int attendue) {
        assertThat(new PlusLongueFile().trouver(files)).isEqualTo(attendue);
    }

    @Test
    void sans_file_c_est_refuse() {
        assertThatThrownBy(() -> new PlusLongueFile().trouver(List.of()))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Aucune file");
    }
}
