package data;

import org.junit.jupiter.params.provider.Arguments;

import java.util.stream.Stream;

public class DataProvider {

    public static Stream<Arguments> viewInfoAboutCoursesAuthors() {
        return Stream.of(
                Arguments.of(
                        "Влад Бурмистров", "https://stepik.org/users/vlad/teach",
                        "Победитель конкурса Stepik Awards в номинации \"Прорыв года\"!"
                ),
                Arguments.of(
                        "IT Guru", "https://stepik.org/users/awilum/teach",
                        "IT Guru входит в ТОП-40 лучших авторов платформы Stepik, а курсы являются победителями Stepik Award и находятся в списке лучших курсов платформы Stepik!"
                )
        );
    }
}
