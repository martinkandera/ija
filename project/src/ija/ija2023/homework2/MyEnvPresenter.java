package ija.ija2023.homework2;

import ija.ija2023.homework2.tool.EnvPresenter;
import ija.ija2023.homework2.tool.common.Position;
import ija.ija2023.homework2.tool.common.ToolEnvironment;
import ija.ija2023.homework2.tool.view.FieldView;

import javax.swing.*;
import java.awt.*;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

public class MyEnvPresenter {
    private final ToolEnvironment env;
    private Map<Position, FieldView> fields;
    private List<MyRobotView> robots;
    JFrame frame;

    public MyEnvPresenter(ToolEnvironment var1) {
        this.env = var1;
        this.fields = new HashMap<>();
        this.robots = new ArrayList<>();
    }

    public void open() {
        try {
            SwingUtilities.invokeAndWait(() -> {
                this.initialize();
                this.frame.setVisible(true);
            });
        } catch (InvocationTargetException | InterruptedException var2) {
            Logger.getLogger(EnvPresenter.class.getName()).log(Level.SEVERE, null, var2);
        }

    }

    protected void init() {
        try {
            SwingUtilities.invokeAndWait(this::initialize);
        } catch (InvocationTargetException | InterruptedException var2) {
            Logger.getLogger(EnvPresenter.class.getName()).log(Level.SEVERE, null, var2);
        }

    }

    public FieldView fieldAt(Position var1) {
        return (FieldView)this.fields.get(var1);
    }

    private void initialize() {
        this.frame = new JFrame("Robot Environment Demo");
        this.frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.frame.setSize(350, 400);
        this.frame.setPreferredSize(new Dimension(350, 400));
        this.frame.setResizable(false);
        int var1 = this.env.rows();
        int var2 = this.env.cols();
        GridLayout var3 = new GridLayout(var1, var2);
        JPanel var4 = new JPanel(var3);

        for(int var5 = 0; var5 < var1; ++var5) {
            for(int var6 = 0; var6 < var2; ++var6) {
                Position var7 = new Position(var5, var6);
                FieldView var8 = new FieldView(this.env, var7);
                var4.add(var8);
                this.fields.put(var7, var8);
            }
        }

        this.env.robots().forEach((var1x) -> {
            MyRobotView var22 = new MyRobotView(this, var1x);
            this.robots.add(var22);
        });
        this.frame.getContentPane().add(var4, "Center");
        this.frame.pack();
    }

    protected List<FieldView> fields() {
        return new ArrayList<>(this.fields.values());
    }
}
