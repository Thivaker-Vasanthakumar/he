package ch.zhaw.freelancer4u.voucher;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.aggregator.ArgumentsAccessor;
import org.junit.jupiter.params.provider.CsvSource;

import ch.zhaw.freelancer4u.model.Job;
import ch.zhaw.freelancer4u.model.JobType;
import ch.zhaw.freelancer4u.model.voucher.TwoForOneVoucher;

public class TwoForOneVoucherTest {

    private Job createJob(double earnings, JobType type) {
        Job job = new Job();
        job.setEarnings(earnings);
        job.setJobType(type);
        return job;
    }

    @Test
    public void testTwoDifferentTypes() {
        TwoForOneVoucher voucher = new TwoForOneVoucher(JobType.TEST);

        List<Job> jobs = new ArrayList<>();
        jobs.add(createJob(77.0, JobType.IMPLEMENT));
        jobs.add(createJob(33.0, JobType.REVIEW));

        double discount = voucher.getDiscount(jobs);

        assertEquals(0.0, discount);
    }

    @Test
    public void testTwoSameType() {
        TwoForOneVoucher voucher = new TwoForOneVoucher(JobType.TEST);

        List<Job> jobs = new ArrayList<>();
        jobs.add(createJob(77.0, JobType.TEST));
        jobs.add(createJob(33.0, JobType.TEST));

        double discount = voucher.getDiscount(jobs);

        assertEquals(55.0, discount);
    }

    @Test
    public void testThreeSameType() {
        TwoForOneVoucher voucher = new TwoForOneVoucher(JobType.REVIEW);

        List<Job> jobs = new ArrayList<>();
        jobs.add(createJob(77.0, JobType.REVIEW));
        jobs.add(createJob(33.0, JobType.REVIEW));
        jobs.add(createJob(99.0, JobType.REVIEW));

        double discount = voucher.getDiscount(jobs);

        assertEquals(104.5, discount);
    }

    @Test
    public void testLastJobDifferentType() {
        TwoForOneVoucher voucher = new TwoForOneVoucher(JobType.REVIEW);

        List<Job> jobs = new ArrayList<>();
        jobs.add(createJob(77.0, JobType.REVIEW));
        jobs.add(createJob(33.0, JobType.REVIEW));
        jobs.add(createJob(99.0, JobType.TEST));

        double discount = voucher.getDiscount(jobs);

        assertEquals(55.0, discount);
    }

    @ParameterizedTest
    @CsvSource({
            "0,0",
            "1,0",
            "2,77",
            "3,115.5",
            "4,154"
    })
    public void testCsvExamples(ArgumentsAccessor args) {
        int count = args.getInteger(0);
        double expected = args.getDouble(1);

        TwoForOneVoucher voucher = new TwoForOneVoucher(JobType.TEST);

        List<Job> jobs = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            jobs.add(createJob(77.0, JobType.TEST));
        }

        double discount = voucher.getDiscount(jobs);

        assertEquals(expected, discount);
    }
}