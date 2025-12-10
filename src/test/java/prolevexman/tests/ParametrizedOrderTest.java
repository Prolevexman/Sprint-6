package prolevexman.tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import prolevexman.annotations.Browser;
import prolevexman.extensions.WebDriverExtension;
import prolevexman.pages.home.HomePageScooter;
import prolevexman.pages.order.OrderClientDataPage;
import prolevexman.pages.order.OrderDeliveryDataPage;
import prolevexman.utils.OrderHelper;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(WebDriverExtension.class)
@Browser(perClass = true)
@DisplayName("Проверка создания заказа")
public class ParametrizedOrderTest {

    @ParameterizedTest
    @MethodSource("faqData")
    void testOrderCreationWithValidData(int testIndex, String buttonDescription, String name, String surname, String address, int metroIndex, String phone, String day, String rentalDescription, String text, String confirmationText, WebDriver driver) {
        HomePageScooter homePage = new HomePageScooter(driver);
        OrderClientDataPage clientData = new OrderClientDataPage(driver);
        OrderDeliveryDataPage deliveryData = new OrderDeliveryDataPage(driver);
        OrderHelper orderHelper = new OrderHelper(driver);

        homePage.openHomePage();
        orderHelper.helperClickOrderButton(buttonDescription);

        clientData.fillName(name)
                .fillSurname(surname)
                .fillAddress(address)
                .chooseMetro(metroIndex)
                .fillPhone(phone)
                .clickProceedButton();

        deliveryData.chooseDate(day)
                .fillRentalData(rentalDescription)
                .chooseColor(testIndex)
                .fillComment(text)
                .clickOrderButton()
                .clickYesButton();

        assertTrue(deliveryData.isConfirmationModalVisible(), "Окно подтверждения заказа не появилось");
        String result = deliveryData.getOrderConfirmationText();
        assertTrue(result.contains(confirmationText),
                () -> String.format("%nОжидался текст: %s%nПолучен: %s", confirmationText, result));
    }

    /**
 * @return Stream аргументов:
 *  - testIndex: для четных и нечетных индексов используются разные цвета
 *  - buttonDescription: описание кнопки заказа ("Кнопка заказа сверху" / "Кнопка заказа снизу")
 *  - name: имя клиента
 *  - surname: фамилия клиента
 *  - address: адрес клиента
 *  - metroIndex: индекс станции метро (0-224)
 *  - phone: телефон клиента
 *  - rentalDate: дата аренды (день в месяце)
 *  - rentalDescription: срок аренды ("сутки" / "двое суток" / "трое суток" / "четверо суток" / "пятеро суток" / "шестеро суток" / "семеро суток")
 *  - comment: комментарий к заказу
 *  - confirmationText: ожидаемый текст подтверждения заказа
 */

    static Stream<Arguments> faqData() {
        return Stream.of(
                Arguments.of(0, "Кнопка заказа сверху", "Вася", "Босой", "улица сезам", 0, "+79999999999", "15", "сутки", "тра-та-та", "Заказ оформлен"),
                Arguments.of(1, "Кнопка заказа снизу", "Дима", "Круг", "Бутырки", 224, "89998456124", "29", "двое суток", "", "Заказ оформлен"),
                Arguments.of(2, "Кнопка заказа снизу", "Петя", "Шотов", "город", 115, "89998456124", "29", "семеро суток", "", "Заказ оформлен")
        );
    }
}
