package com.dwijanand.foodcatalogue;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.springframework.boot.SpringApplication;

import static org.assertj.core.api.Assertions.assertThat;

class FoodCatalogueMicroservicesApplicationTest {

    @Test
    void main_shouldInvokeSpringApplicationRun() {
        try (MockedStatic<SpringApplication> mocked = Mockito.mockStatic(SpringApplication.class)) {
            mocked.when(() -> SpringApplication.run(FoodCatalogueMicroservicesApplication.class, new String[]{}))
                    .thenReturn(null);

            FoodCatalogueMicroservicesApplication.main(new String[]{});

            mocked.verify(() -> SpringApplication.run(FoodCatalogueMicroservicesApplication.class, new String[]{}));
        }

        // simple assertion to satisfy test framework (not strictly necessary)
        assertThat(FoodCatalogueMicroservicesApplication.class).isNotNull();
    }
}

