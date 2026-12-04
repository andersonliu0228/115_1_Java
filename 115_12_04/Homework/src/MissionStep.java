// 類別：MissionStep（任務日誌的一步）
// 意義：保存任務中某一步的指令、執行後能源與結果。
public class MissionStep {
    private final int command;
    private final int energy;
    private final String result;

    public MissionStep(int command, int energy, String result) {
        this.command = command;
        this.energy = energy;
        this.result = result;
    }

    public int getCommand() { return command; }
    public int getEnergy() { return energy; }
    public String getResult() { return result; }
    public boolean isSuccessful() { return "成功".equals(result); }
}
