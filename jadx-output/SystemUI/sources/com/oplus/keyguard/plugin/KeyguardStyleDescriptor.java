package com.oplus.keyguard.plugin;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import com.android.systemui.communal.widgets.CommunalWidgetHost$$ExternalSyntheticOutline0;
import com.oplus.keyguard.CommonConstants;
import com.oplus.keyguard.compat.graphics.CompatTypeface;
import com.oplus.keyguard.config.ClockColor;
import com.oplus.keyguard.config.ClockGridSize;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class KeyguardStyleDescriptor {
    private final Function2 sendCommand;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class ReadOnlyKeyguardStyleDescriptor extends KeyguardStyleDescriptor {
        public static final ReadOnlyKeyguardStyleDescriptor INSTANCE = new ReadOnlyKeyguardStyleDescriptor(new Function2() { // from class: com.oplus.keyguard.plugin.KeyguardStyleDescriptor.ReadOnlyKeyguardStyleDescriptor.1
            @Override // kotlin.jvm.functions.Function2
            public final Bundle invoke(String str, Bundle bundle) {
                return null;
            }
        });

        @Override // com.oplus.keyguard.plugin.KeyguardStyleDescriptor
        public void setClockColor(ClockColor clockColor) {
        }

        @Override // com.oplus.keyguard.plugin.KeyguardStyleDescriptor
        public void setClockFont(String str) {
        }

        @Override // com.oplus.keyguard.plugin.KeyguardStyleDescriptor
        public void setClockFontWeight(int i) {
        }

        @Override // com.oplus.keyguard.plugin.KeyguardStyleDescriptor
        public void setClockLandFontHeight(int i) {
        }

        @Override // com.oplus.keyguard.plugin.KeyguardStyleDescriptor
        public void setClockPortFontHeight(int i) {
        }

        @Override // com.oplus.keyguard.plugin.KeyguardStyleDescriptor
        public void setClockPosition(Rect rect) {
        }

        @Override // com.oplus.keyguard.plugin.KeyguardStyleDescriptor
        public void setClockStyle(int i) {
        }

        @Override // com.oplus.keyguard.plugin.KeyguardStyleDescriptor
        public void setConfigPackageName(String str) {
        }

        @Override // com.oplus.keyguard.plugin.KeyguardStyleDescriptor
        public void setExtraMessageType(int i) {
        }

        @Override // com.oplus.keyguard.plugin.KeyguardStyleDescriptor
        public void setUiStateClockPosition(int i, Rect rect) {
        }

        @Override // com.oplus.keyguard.plugin.KeyguardStyleDescriptor
        public void setWidgetInfo(String str) {
        }
    }

    public KeyguardStyleDescriptor(Function2 function2) {
        this.sendCommand = function2;
    }

    public ClockColor getClockColor() {
        Bundle bundle = (Bundle) this.sendCommand.invoke("getClockColor", null);
        if (bundle == null) {
            return new ClockColor(0, 0, null, null, 15, null);
        }
        int i = bundle.getInt("clockColorMode", 3);
        int i2 = bundle.getInt("clockPrimaryColor", -1);
        float[] floatArray = bundle.getFloatArray("clockColorHsl");
        if (floatArray == null) {
            floatArray = new float[]{0.0f, 0.0f, 0.0f};
        }
        return new ClockColor(i, i2, floatArray, bundle.containsKey("colorSeed") ? Integer.valueOf(bundle.getInt("colorSeed")) : null);
    }

    public String getClockFont() {
        String string;
        Bundle bundle = (Bundle) this.sendCommand.invoke("getClockFont", null);
        return (bundle == null || (string = bundle.getString("fontFamily")) == null) ? CompatTypeface.DEFAULT_FAMILY : string;
    }

    public int getClockFontWeight() {
        Bundle bundle = (Bundle) this.sendCommand.invoke("getClockFontWeight", null);
        if (bundle != null) {
            return bundle.getInt("fontWeight", 500);
        }
        return 500;
    }

    public ClockGridSize getClockGridSize() {
        Bundle bundle = (Bundle) this.sendCommand.invoke("getClockGridSize", null);
        return new ClockGridSize(bundle != null ? bundle.getInt("gridColumn", 1) : 1, bundle != null ? bundle.getInt("gridRow", 1) : 1);
    }

    public int getClockLandFontHeight() {
        Bundle bundle = (Bundle) this.sendCommand.invoke("getClockLandFontHeight", null);
        if (bundle != null) {
            return bundle.getInt("fontHeight", 800);
        }
        return 800;
    }

    public int getClockMaxHeight() {
        Bundle bundle = (Bundle) this.sendCommand.invoke("getClockMaxHeight", null);
        if (bundle != null) {
            return bundle.getInt("maxHeight", 0);
        }
        return 0;
    }

    public int getClockMinHeight() {
        Bundle bundle = (Bundle) this.sendCommand.invoke("getClockMinHeight", null);
        if (bundle != null) {
            return bundle.getInt("minHeight", 0);
        }
        return 0;
    }

    public int getClockPortFontHeight() {
        Bundle bundle = (Bundle) this.sendCommand.invoke("getClockPortFontHeight", null);
        if (bundle != null) {
            return bundle.getInt("fontHeight", 800);
        }
        return 800;
    }

    public RectF getClockPosition() {
        Bundle bundle = (Bundle) this.sendCommand.invoke("getClockPosition", null);
        RectF rectF = bundle != null ? (RectF) bundle.getParcelable("rect", RectF.class) : null;
        return rectF == null ? new RectF() : rectF;
    }

    public int getClockStyle() {
        Bundle bundle = (Bundle) this.sendCommand.invoke("getClockStyle", null);
        return bundle != null ? bundle.getInt("clockStyle", CommonConstants.INSTANCE.getDEFAULT_CLOCK_STYLE().getIndex()) : CommonConstants.INSTANCE.getDEFAULT_CLOCK_STYLE().getIndex();
    }

    public String getConfigPackageName() {
        Bundle bundle = (Bundle) this.sendCommand.invoke("getConfigPackageName", null);
        if (bundle != null) {
            return bundle.getString("pkg");
        }
        return null;
    }

    public String getDisplayedPackageName() {
        Bundle bundle = (Bundle) this.sendCommand.invoke("getDisplayedPackageName", null);
        if (bundle != null) {
            return bundle.getString("pkg");
        }
        return null;
    }

    public Integer getExtraMessageType() {
        Bundle bundle = (Bundle) this.sendCommand.invoke("getExtraMessageType", null);
        if (bundle != null) {
            return Integer.valueOf(bundle.getInt("extraMessageType"));
        }
        return null;
    }

    public final Function2 getSendCommand() {
        return this.sendCommand;
    }

    public String getWidgetInfo() {
        Bundle bundle = (Bundle) this.sendCommand.invoke("getWidgetInfo", null);
        if (bundle != null) {
            return bundle.getString("widgetInfo");
        }
        return null;
    }

    public void setClockColor(ClockColor clockColor) {
        Function2 function2 = this.sendCommand;
        Bundle bundle = new Bundle();
        bundle.putInt("clockColorMode", clockColor.getColorMode());
        bundle.putInt("clockPrimaryColor", clockColor.getColor());
        bundle.putFloatArray("clockColorHsl", clockColor.getColorHSL());
        Integer colorSeed = clockColor.getColorSeed();
        if (colorSeed != null) {
            bundle.putInt("colorSeed", colorSeed.intValue());
        }
        function2.invoke("setClockColor", bundle);
    }

    public void setClockFont(String str) {
        Function2 function2 = this.sendCommand;
        Bundle bundle = new Bundle();
        bundle.putString("fontFamily", str);
        function2.invoke("setClockFont", bundle);
    }

    public void setClockFontWeight(int i) {
        Function2 function2 = this.sendCommand;
        Bundle bundle = new Bundle();
        bundle.putInt("fontWeight", i);
        function2.invoke("setClockFontWeight", bundle);
    }

    public void setClockLandFontHeight(int i) {
        Function2 function2 = this.sendCommand;
        Bundle bundle = new Bundle();
        bundle.putInt("fontHeight", i);
        function2.invoke("setClockLandFontHeight", bundle);
    }

    public void setClockPortFontHeight(int i) {
        Function2 function2 = this.sendCommand;
        Bundle bundle = new Bundle();
        bundle.putInt("fontHeight", i);
        function2.invoke("setClockPortFontHeight", bundle);
    }

    public void setClockPosition(Rect rect) {
        Function2 function2 = this.sendCommand;
        Bundle bundle = new Bundle();
        bundle.putParcelable("rect", rect);
        function2.invoke("setClockPosition", bundle);
    }

    public void setClockStyle(int i) {
        Function2 function2 = this.sendCommand;
        Bundle bundle = new Bundle();
        bundle.putInt("clockStyle", i);
        function2.invoke("setClockStyle", bundle);
    }

    public void setConfigPackageName(String str) {
        Function2 function2 = this.sendCommand;
        Bundle bundle = new Bundle();
        bundle.putString("pkg", str);
        function2.invoke("setConfigPackageName", bundle);
    }

    public void setExtraMessageType(int i) {
        Function2 function2 = this.sendCommand;
        Bundle bundle = new Bundle();
        bundle.putInt("extraMessageType", i);
        function2.invoke("setExtraMessageType", bundle);
    }

    public void setUiStateClockPosition(int i, Rect rect) {
        Function2 function2 = this.sendCommand;
        Bundle bundleM = CommunalWidgetHost$$ExternalSyntheticOutline0.m(i, LauncherMessenger.KEY_UI_STATE);
        bundleM.putIntArray(LauncherMessenger.KEY_UI_STATE_CLOCK_POSITION, new int[]{rect.left, rect.top, rect.right, rect.bottom});
        function2.invoke("setUiStateClockPosition", bundleM);
    }

    public void setWidgetInfo(String str) {
        Function2 function2 = this.sendCommand;
        Bundle bundle = new Bundle();
        bundle.putString("widgetInfo", str);
        function2.invoke("setWidgetInfo", bundle);
    }
}
