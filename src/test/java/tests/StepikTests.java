package tests;

import data.Subject;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import pages.StepikMainPage;

public class StepikTests extends BaseTest {

    StepikMainPage stepikMainPage = new StepikMainPage();

    @Tag("Smoke")
    @EnumSource(Subject.class)
    @ParameterizedTest(name = "Поиск курсов по '{0}' через каталог")
    public void findCoursesBySubjectNameInCatalogTest(Subject subject) {
        stepikMainPage.openPage()
                .openCatalogDropdown()
                .selectItRubricInCatalog()
                .selectSubjectInRubric(subject.name())
                .checkHeader(subject.name())
                .checkSearchItemsArePresent();
    }

    @Tag("Smoke")
    @CsvSource(value = {
            "Python, 100000, 3",
            "Java, 80000, 1",
            "C#, 50000, 10"
    })
    @ParameterizedTest(name = "Поиск курсов по '{0}' по цене, большей {1}")
    public void findCoursesBySubjectNameAndPriceTest(String subject, String price, int searchItemCount) {
        stepikMainPage.openPage()
                .searchSubjectBySearchField(subject)
                .setPriceFrom(price)
                .checkSearchItemsArePresent()
                .checkSearchItemsCount(searchItemCount);
    }

    @Tag("Regress")
    @ValueSource(strings = {"Go", "Linux", "C#"})
    @ParameterizedTest(name = "Просмотр самых полпулярных курсов по '{0}'")
    public void findPopularCoursesBySubjectNameTest(String subject) {
        stepikMainPage.openPage()
                .searchPopularCoursesByName(subject)
                .checkHeader(subject)
                .checkSearchItemsArePresent()
                .checkSearchItemsContainsSubject(subject);
    }

    @Tag("Regress")
    @CsvFileSource(resources = "/testdata/organizationInfo.csv")
    @ParameterizedTest(name = "Просмотр информации о компании '{0}', размещающей курсы на Stepik")
    public void viewInfoAboutOrganizationsThatOfferCoursesTest(String organizationName, String url, String pageTitle) {
        stepikMainPage.openPage()
                .selectOrganizationByName(organizationName)
                .checkPageUrl(url)
                .checkHeader(pageTitle);
    }

    @Tag("Regress")
    @MethodSource("data.DataProvider#viewInfoAboutCoursesAuthors")
    @ParameterizedTest(name = "Просмотр информации об авторе '{0}'")
    public void viewInfoAboutCoursesAuthorsTest(String authorName, String url, String authorInfo) {
        stepikMainPage.openPage()
                .selectPopularAuthorByName(authorName)
                .checkHeader(authorName)
                .checkPageUrl(url)
                .checkInfoAboutAuthor(authorInfo);
    }
}
