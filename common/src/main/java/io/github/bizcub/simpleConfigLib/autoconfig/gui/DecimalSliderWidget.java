package io.github.bizcub.simpleConfigLib.autoconfig.gui;

import io.github.bizcub.simpleConfigLib.autoconfig.annotation.DecimalSlider;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.network.chat.Component;

import java.text.NumberFormat;
import java.util.function.DoubleConsumer;

final class DecimalSliderWidget extends AbstractSliderButton {
    private final DecimalSlider slider;
    private final DoubleConsumer onApply;
    private final NumberFormat format;
    private double current;

    DecimalSliderWidget(int width, DecimalSlider slider, double initial, DoubleConsumer onApply) {
        super(0, 0, width, 20, Component.empty(), normalized(slider, initial));
        this.slider = slider;
        this.onApply = onApply;
        this.current = initial;
        this.format = slider.percent() ? NumberFormat.getPercentInstance() : NumberFormat.getNumberInstance();
        this.format.setMaximumFractionDigits(8);
        updateMessage();
    }

    private static double normalized(DecimalSlider slider, double initial) {
        double range = slider.max() - slider.min();
        if (!Double.isFinite(range) || range <= 0
                || !Double.isFinite(slider.step()) || slider.step() <= 0
                || range / slider.step() > Long.MAX_VALUE) {
            throw new IllegalArgumentException("Invalid decimal slider bounds or step");
        }
        return Math.clamp((initial - slider.min()) / range, 0.0, 1.0);
    }

    @Override
    protected void updateMessage() {
        setMessage(Component.literal(this.format.format(this.current)));
    }

    @Override
    protected void applyValue() {
        double min = this.slider.min();
        double max = this.slider.max();
        double step = this.slider.step();
        double steps = (max - min) / step;
        this.current = this.value >= 1.0 ? max : Math.clamp(min + Math.round(this.value * steps) * step, min, max);
        this.onApply.accept(this.current);
    }
}
