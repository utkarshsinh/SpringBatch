package com.javatechie.spring.batch.config;

import com.javatechie.spring.batch.entity.Customer;
import com.javatechie.spring.batch.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.springframework.batch.item.ExecutionContext;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;

class CustomerCsvReaderTest {

    @Test
    void readsCustomersFromTheTestClasspath() throws Exception {
        var config = new SpringBatchConfig(mock(CustomerRepository.class));
        var reader = config.reader();

        // Maven puts src/test/resources ahead of the application's resources.
        reader.open(new ExecutionContext());
        try {
            Customer first = reader.read();
            assertNotNull(first);
            assertEquals(900001, first.getId());
            assertEquals("United States", first.getCountry());

            Customer second = reader.read();
            assertNotNull(second);
            assertEquals(900002, second.getId());
            assertEquals("Canada", second.getCountry());
            assertNull(reader.read());
        } finally {
            reader.close();
        }
    }
}
