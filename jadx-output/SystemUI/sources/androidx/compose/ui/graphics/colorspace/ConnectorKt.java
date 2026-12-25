package androidx.compose.ui.graphics.colorspace;

import androidx.collection.IntObjectMapKt;
import androidx.collection.MutableIntObjectMap;
import androidx.compose.ui.graphics.colorspace.RenderIntent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class ConnectorKt {
    private static final MutableIntObjectMap Connectors;

    static {
        ColorSpaces colorSpaces = ColorSpaces.INSTANCE;
        int id$ui_graphics = colorSpaces.getSrgb().getId$ui_graphics();
        int id$ui_graphics2 = colorSpaces.getSrgb().getId$ui_graphics();
        RenderIntent.Companion companion = RenderIntent.Companion;
        Connectors = IntObjectMapKt.mutableIntObjectMapOf(id$ui_graphics | (id$ui_graphics2 << 6) | (companion.m3201getPerceptualuksYyKA() << 12), Connector.Companion.identity$ui_graphics(colorSpaces.getSrgb()), colorSpaces.getSrgb().getId$ui_graphics() | (colorSpaces.getOklab().getId$ui_graphics() << 6) | (companion.m3201getPerceptualuksYyKA() << 12), new Connector(colorSpaces.getSrgb(), colorSpaces.getOklab(), companion.m3201getPerceptualuksYyKA()), colorSpaces.getOklab().getId$ui_graphics() | (colorSpaces.getSrgb().getId$ui_graphics() << 6) | (companion.m3201getPerceptualuksYyKA() << 12), new Connector(colorSpaces.getOklab(), colorSpaces.getSrgb(), companion.m3201getPerceptualuksYyKA()));
    }

    public static final MutableIntObjectMap getConnectors() {
        return Connectors;
    }
}
