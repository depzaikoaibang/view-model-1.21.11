package ru.harimasa.viewmodel.config;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import ru.harimasa.viewmodel.ViewModel;

import java.util.function.Consumer;

public class VMScreen extends Screen {
    private final Screen parent;

    public VMScreen(Screen parent) {
        super(Text.translatable("screen.viewmodel.title"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        VMConfig cfg = ViewModel.CONFIG;
        int col1 = this.width / 2 - 155;
        int col2 = this.width / 2 + 5;
        int y = 32;
        int step = 24;

        this.addDrawableChild(ButtonWidget.builder(
                Text.translatable("option.viewmodel.enabled").append(": " + (cfg.enabled ? "ON" : "OFF")),
                btn -> {
                    cfg.enabled = !cfg.enabled;
                    cfg.save();
                    btn.setMessage(Text.translatable("option.viewmodel.enabled").append(": " + (cfg.enabled ? "ON" : "OFF")));
                }
        ).dimensions(col1, y, 150, 20).build());

        this.addDrawableChild(new IntSlider(col2, y, 150, 20, "option.viewmodel.swing_speed", 1, 25, cfg.swingSpeed, val -> {
            cfg.swingSpeed = val;
            cfg.save();
        }));

        y += step + 4;

        this.addDrawableChild(new FloatSlider(col1, y, 150, 20, "option.viewmodel.main_x", -2.0f, 2.0f, cfg.mainX, v -> { cfg.mainX = v; cfg.save(); }));
        this.addDrawableChild(new FloatSlider(col2, y, 150, 20, "option.viewmodel.off_x", -2.0f, 2.0f, cfg.offX, v -> { cfg.offX = v; cfg.save(); }));
        y += step;

        this.addDrawableChild(new FloatSlider(col1, y, 150, 20, "option.viewmodel.main_y", -2.0f, 2.0f, cfg.mainY, v -> { cfg.mainY = v; cfg.save(); }));
        this.addDrawableChild(new FloatSlider(col2, y, 150, 20, "option.viewmodel.off_y", -2.0f, 2.0f, cfg.offY, v -> { cfg.offY = v; cfg.save(); }));
        y += step;

        this.addDrawableChild(new FloatSlider(col1, y, 150, 20, "option.viewmodel.main_z", -2.0f, 2.0f, cfg.mainZ, v -> { cfg.mainZ = v; cfg.save(); }));
        this.addDrawableChild(new FloatSlider(col2, y, 150, 20, "option.viewmodel.off_z", -2.0f, 2.0f, cfg.offZ, v -> { cfg.offZ = v; cfg.save(); }));
        y += step;

        this.addDrawableChild(new FloatSlider(col1, y, 150, 20, "option.viewmodel.main_rx", -180f, 180f, cfg.mainRotX, v -> { cfg.mainRotX = v; cfg.save(); }));
        this.addDrawableChild(new FloatSlider(col2, y, 150, 20, "option.viewmodel.off_rx", -180f, 180f, cfg.offRotX, v -> { cfg.offRotX = v; cfg.save(); }));
        y += step;

        this.addDrawableChild(new FloatSlider(col1, y, 150, 20, "option.viewmodel.main_ry", -180f, 180f, cfg.mainRotY, v -> { cfg.mainRotY = v; cfg.save(); }));
        this.addDrawableChild(new FloatSlider(col2, y, 150, 20, "option.viewmodel.off_ry", -180f, 180f, cfg.offRotY, v -> { cfg.offRotY = v; cfg.save(); }));
        y += step;

        this.addDrawableChild(new FloatSlider(col1, y, 150, 20, "option.viewmodel.main_rz", -180f, 180f, cfg.mainRotZ, v -> { cfg.mainRotZ = v; cfg.save(); }));
        this.addDrawableChild(new FloatSlider(col2, y, 150, 20, "option.viewmodel.off_rz", -180f, 180f, cfg.offRotZ, v -> { cfg.offRotZ = v; cfg.save(); }));
        y += step;

        this.addDrawableChild(new FloatSlider(col1, y, 150, 20, "option.viewmodel.main_scale", 0.1f, 2.5f, cfg.mainScale, v -> { cfg.mainScale = v; cfg.save(); }));
        this.addDrawableChild(new FloatSlider(col2, y, 150, 20, "option.viewmodel.off_scale", 0.1f, 2.5f, cfg.offScale, v -> { cfg.offScale = v; cfg.save(); }));
        y += step + 6;

        this.addDrawableChild(ButtonWidget.builder(Text.translatable("option.viewmodel.reset"), btn -> {
            cfg.reset();
            this.clearAndInit();
        }).dimensions(col1, y, 150, 20).build());

        this.addDrawableChild(ButtonWidget.builder(ScreenTexts.DONE, btn -> this.close())
                .dimensions(col2, y, 150, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, 12, 0xFFFFFF);
    }

    @Override
    public void close() {
        if (this.client != null) {
            this.client.setScreen(this.parent);
        }
    }

    private static class FloatSlider extends SliderWidget {
        private final String key;
        private final float min, max;
        private final Consumer<Float> onChange;

        public FloatSlider(int x, int y, int w, int h, String key, float min, float max, float current, Consumer<Float> onChange) {
            super(x, y, w, h, Text.empty(), (current - min) / (max - min));
            this.key = key;
            this.min = min;
            this.max = max;
            this.onChange = onChange;
            updateMessage();
        }

        @Override
        protected void updateMessage() {
            float val = min + (float) this.value * (max - min);
            setMessage(Text.translatable(key).append(String.format(": %.2f", val)));
        }

        @Override
        protected void applyValue() {
            float val = min + (float) this.value * (max - min);
            onChange.accept(val);
        }
    }

    private static class IntSlider extends SliderWidget {
        private final String key;
        private final int min, max;
        private final Consumer<Integer> onChange;

        public IntSlider(int x, int y, int w, int h, String key, int min, int max, int current, Consumer<Integer> onChange) {
            super(x, y, w, h, Text.empty(), (double) (current - min) / (max - min));
            this.key = key;
            this.min = min;
            this.max = max;
            this.onChange = onChange;
            updateMessage();
        }

        @Override
        protected void updateMessage() {
            int val = (int) Math.round(min + this.value * (max - min));
            setMessage(Text.translatable(key).append(": " + val));
        }

        @Override
        protected void applyValue() {
            int val = (int) Math.round(min + this.value * (max - min));
            onChange.accept(val);
        }
    }
}
