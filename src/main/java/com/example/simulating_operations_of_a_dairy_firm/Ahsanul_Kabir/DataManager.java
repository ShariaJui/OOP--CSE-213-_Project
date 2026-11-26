
package com.example.simulating_operations_of_a_dairy_firm.Ahsanul_Kabir;

public class DataManager {

    public static void loadAllData() {

        DairyData.batches =
                FileStorage.loadRecords("batches.csv");

        DairyData.pasteurizationRecords =
                FileStorage.loadRecords("pasteurization.csv");

        DairyData.qualityApprovals =
                FileStorage.loadRecords("quality_approval.csv");

        DairyData.shiftAssignments =
                FileStorage.loadRecords("shift_assignments.csv");

        DairyData.packagingRecords =
                FileStorage.loadRecords("packaging.csv");

        DairyData.machineBreakdowns =
                FileStorage.loadRecords("machine_breakdowns.csv");

        DairyData.productionHistory =
                FileStorage.loadRecords("production_history.csv");

        DairyData.sanitationRecords =
                FileStorage.loadRecords("sanitation.csv");

        DairyData.chemicalAnalyses =
                FileStorage.loadRecords("chemical_analysis.csv");

        DairyData.microbiologyTests =
                FileStorage.loadRecords("microbiology_tests.csv");

        DairyData.nonConformanceReports =
                FileStorage.loadRecords("non_conformance.csv");

        DairyData.packagingIntegrityTests =
                FileStorage.loadRecords("packaging_integrity.csv");

        DairyData.hygieneTickets =
                FileStorage.loadRecords("hygiene_tickets.csv");

        DairyData.reinspectionRecords =
                FileStorage.loadRecords("reinspection.csv");

        DairyData.rejectedBatchLogs =
                FileStorage.loadRecords("rejected_batches.csv");

        DairyData.weeklyQualitySummaries =
                FileStorage.loadRecords("weekly_quality_summary.csv");
    }

}
