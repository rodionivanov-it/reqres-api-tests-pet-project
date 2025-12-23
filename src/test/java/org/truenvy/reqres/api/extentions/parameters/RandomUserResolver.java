package org.truenvy.reqres.api.extentions.parameters;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.ParameterContext;
import org.junit.jupiter.api.extension.ParameterResolutionException;
import org.junit.jupiter.api.extension.ParameterResolver;
import org.truenvy.reqres.data.factory.ReqresTestDataFactory;
import org.truenvy.reqres.rest.models.requests.users.RequestUser;

public class RandomUserResolver implements ParameterResolver {
    @Override
    public boolean supportsParameter(ParameterContext parameterContext, ExtensionContext extensionContext) throws ParameterResolutionException {
        return parameterContext.isAnnotated(RandomUser.class);
    }

    @Override
    public Object resolveParameter(ParameterContext parameterContext, ExtensionContext extensionContext) throws ParameterResolutionException {
        Class<?> type = parameterContext.getParameter().getType();
        if (type.equals(RequestUser.class)) {
            return ReqresTestDataFactory.generateUserData();
        }
        throw new ParameterResolutionException("No random generator implemented for " + type);
    }
}
