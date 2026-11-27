import java.util.Arrays;

// 類別：MissionLog（任務入口與報表）
// 意義：執行固定任務腳本並列印任務日誌與摘要。
public class MissionLog {
    public static void main(String[] args) {
        int[] script = {1, 1, 2};
        runMission(script, 20, 0);
    }

    static void runMission(int[] script, int energy, int samples) {
        Rover rover = new Rover(energy, samples);
        Mission mission = new Mission(rover);
        mission.run(script);
        printReplay(mission);
        System.out.println("指令次數[0..3]=" + Arrays.toString(mission.countCommands()));
        printSummary(script.length, mission);
        System.out.println("最終能源=" + rover.getEnergy() + ", 樣本數=" + rover.getSamples()
                + ", 行動次數=" + rover.getActionCount() + " -> " + mission.getOutcome());
        System.out.println("電量百分比=" + rover.getEnergy() / 20.0 * 100);
    }

    static void printReplay(Mission mission) {
        System.out.println("=== 任務回放 ===");
        for (int i = 0; i < mission.getStepCount(); i++) {
            MissionStep step = mission.getStep(i);
            System.out.println("步驟 " + (i + 1) + ": 指令=" + step.getCommand()
                    + ", 結果=" + step.getResult() + ", 能源=" + step.getEnergy());
        }
    }

    static void printSummary(int scriptLength, Mission mission) {
        System.out.println("步數=" + mission.getStepCount() + ", 成功=" + mission.countOk()
                + ", 拒絕=" + mission.countRejected()
                + ", 略過=" + (scriptLength - mission.getStepCount()));
        if (mission.getStepCount() == 0) {
            System.out.println("最低能源=無紀錄");
        } else {
            System.out.println("最低能源=" + mission.lowestEnergy());
        }
    }
}
