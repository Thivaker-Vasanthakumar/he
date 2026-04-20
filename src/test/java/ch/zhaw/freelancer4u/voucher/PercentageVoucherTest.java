package ch.zhaw.freelancer4u.voucher;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import ch.zhaw.freelancer4u.model.Job;
import ch.zhaw.freelancer4u.model.voucher.PercentageVoucher;

public class PercentageVoucherTest {

    private Job createJob(double earnings) {
        Job job = new Job();
        job.setEarnings(earnings);
        return job;
    }

    @Test
    public void testEmpty() {
        PercentageVoucher voucher = new PercentageVoucher(10);
        List<Job> jobs = new ArrayList<>();
        double discount = voucher.getDiscount(jobs);
        assertEquals(0.0, discount);
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 5, 20, 49, 50})
    public void testSingleJob(int percentage) {
        PercentageVoucher voucher = new PercentageVoucher(percentage);
        List<Job> jobs = new ArrayList<>();
        jobs.add(createJob(50.0));
        double discount = voucher.getDiscount(jobs);
        assertEquals(50.0 * percentage / 100.0, discount);
    }

    @Test
    public void testTwoJobsFortyTwoPercent() {
        PercentageVoucher voucher = new PercentageVoucher(42);
        List<Job> jobs = new ArrayList<>();
        jobs.add(createJob(42.0));
        jobs.add(createJob(77.0));
        double discount = voucher.getDiscount(jobs);
        assertEquals(49.98, discount, 0.001);
    }

    @Test
    public void testWithMockito() {
        Job job1 = mock(Job.class);
        when(job1.getEarnings()).thenReturn(42.0);

        Job job2 = mock(Job.class);
        when(job2.getEarnings()).thenReturn(77.0);

        List<Job> jobs = new ArrayList<>();
        jobs.add(job1);
        jobs.add(job2);

        PercentageVoucher voucher = new PercentageVoucher(42);
        double discount = voucher.getDiscount(jobs);

        assertEquals(49.98, discount, 0.001);
    }

    @Test
    public void testDiscountNegative() {
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            new PercentageVoucher(-5);
        });
        assertEquals("Error: Discount value must be greater zero.", exception.getMessage());
    }

    @Test
    public void testDiscountZero() {
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            new PercentageVoucher(0);
        });
        assertEquals("Error: Discount value must be greater zero.", exception.getMessage());
    }

    @Test
    public void testDiscountTooHigh() {
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            new PercentageVoucher(60);
        });
        assertEquals("Error: Discount value must less or equal 50.", exception.getMessage());
    }
}