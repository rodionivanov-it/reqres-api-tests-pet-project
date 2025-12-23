package org.truenvy.reqres.data.factory;

import com.github.javafaker.Faker;
import org.truenvy.reqres.configs.ConfigProvider;
import org.truenvy.reqres.rest.models.requests.users.RequestUser;

public class ReqresTestDataFactory {
    private static final Faker FAKER = ConfigProvider.INSTANCE.getFaker();

    private ReqresTestDataFactory() {
    }

    public static RequestUser generateUserData() {
        return RequestUser.builder()
                .name(FAKER.name().firstName())
                .job(FAKER.job().title())
                .build();

    }
}
