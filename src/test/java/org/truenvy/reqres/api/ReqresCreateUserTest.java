package org.truenvy.reqres.api;

import io.qameta.allure.Epic;
import io.qameta.allure.Epics;
import io.qameta.allure.Stories;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.truenvy.reqres.api.extentions.parameters.RandomUser;
import org.truenvy.reqres.api.extentions.parameters.RandomUserResolver;
import org.truenvy.reqres.asserters.CreateUserCustomAssert;
import org.truenvy.reqres.api.base.AbstractBaseTest;
import org.truenvy.reqres.rest.models.requests.users.RequestUser;

@Epics({
        @Epic("Reqres")
})
@Stories({
        @Story("Create user")
})
@ExtendWith(RandomUserResolver.class)
public class ReqresCreateUserTest extends AbstractBaseTest {
    private static final int CREATED = 201;

    @Test
    @DisplayName("Reqres :: create user :: positive test")
    void createUser_positiveTest(@RandomUser RequestUser randomUser) {
        // when
        var updateUserResponse = reqresApiClient.createUser(randomUser);

        // then
        CreateUserCustomAssert.assertThat(updateUserResponse)
                .hasStatusCode(CREATED)
                .hasUserData(randomUser)
                .hasIdNotNull()
                .hasCreatedAtNotNull();
    }
}
