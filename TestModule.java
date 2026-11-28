import java.util.ArrayList;

public class TestModule{
    public static void main(String[] args){
        Programme pro = new Programme("Computers");
        ArrayList<Module> mods = new ArrayList<>();
        
        Module mod = new Module("CS1101", "Games");
        Module mod2 = new Module("CS4013", "OOD");
        mods.add(mod);
        mods.add(mod2);
        mods.add(new Module("CS4023","Operating Systems"));
        
        for (Module module: mods)
            pro.addModule(module);
        mods.get(2).setGrade(Grade.B1);
        
        mod.setGrade(Grade.A1);
        mod2.setGrade(Grade.A2);
        
        for(Module module: pro.getModules()){
            System.out.printf("%s %s is graded: %s\n ", module.getCode(), module.getName(), module.getGrade());
        }
    }
}