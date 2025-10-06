package PCBuilder;


// Builder Interface
interface PCBuilder {
    void buildCPU();

    void buildGPU();

    void buildRAM();

    void buildStorage();

    void buildPSU();

    PC getResult();
}

// Product
class PC {
    private String CPU;
    private String GPU;
    private int RAM; // in GB
    private int storage; // in GB
    private String PSU;

    public void setCPU(String CPU) {
        this.CPU = CPU;
    }

    public void setGPU(String GPU) {
        this.GPU = GPU;
    }

    public void setRAM(int RAM) {
        this.RAM = RAM;
    }

    public void setStorage(int storage) {
        this.storage = storage;
    }

    public void setPSU(String PSU) {
        this.PSU = PSU;
    }

    @Override
    public String toString() {
        return "PC [CPU=" + CPU + ", GPU=" + GPU + ", RAM=" + RAM +
                "GB, Storage=" + storage + "GB, PSU=" + PSU + "]";
    }
}

// Concrete Builder for Gaming PC
class GamingPCBuilder implements PCBuilder {
    private final PC pc = new PC();

    public void buildCPU() {
        pc.setCPU("Intel i9");
    }

    public void buildGPU() {
        pc.setGPU("NVIDIA RTX 4090");
    }

    public void buildRAM() {
        pc.setRAM(32);
    }

    public void buildStorage() {
        pc.setStorage(2000);
    }

    public void buildPSU() {
        pc.setPSU("850W");
    }

    public PC getResult() {
        return pc;
    }
}

// Concrete Builder for Office PC
class OfficePCBuilder implements PCBuilder {
    private final PC pc = new PC();

    public void buildCPU() {
        pc.setCPU("Intel i5");
    }

    public void buildGPU() {
        pc.setGPU("Integrated GPU");
    }

    public void buildRAM() {
        pc.setRAM(16);
    }

    public void buildStorage() {
        pc.setStorage(500);
    }

    public void buildPSU() {
        pc.setPSU("500W");
    }

    public PC getResult() {
        return pc;
    }
}

// Director
class Director {
    private PCBuilder builder;

    public Director(PCBuilder builder) {
        this.builder = builder;
    }

    public void changeBuilder(PCBuilder builder) {
        this.builder = builder;
    }

    public void constructBasicPC() {
        builder.buildCPU();
        builder.buildRAM();
        builder.buildStorage();
    }

    public void constructFullPC() {
        builder.buildCPU();
        builder.buildGPU();
        builder.buildRAM();
        builder.buildStorage();
        builder.buildPSU();
    }
}

// Client
public class BuilderPatternDemo {
    public static void main(String[] args) {
        System.out.println("---- Gaming PC ----");
        PCBuilder gamingBuilder = new GamingPCBuilder();
        Director director = new Director(gamingBuilder);

        director.constructBasicPC();
        PC basicGamingPC = gamingBuilder.getResult();
        System.out.println("Basic: " + basicGamingPC);

        director.constructFullPC();
        PC fullGamingPC = gamingBuilder.getResult();
        System.out.println("Full: " + fullGamingPC);

        System.out.println("\n---- Office PC ----");
        PCBuilder officeBuilder = new OfficePCBuilder();
        director.changeBuilder(officeBuilder);

        director.constructBasicPC();
        PC basicOfficePC = officeBuilder.getResult();
        System.out.println("Basic: " + basicOfficePC);

        director.constructFullPC();
        PC fullOfficePC = officeBuilder.getResult();
        System.out.println("Full: " + fullOfficePC);
    }
}

