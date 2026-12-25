package com.coui.animatekit.view.property;

import com.coui.animatekit.core.property.ComboProperties;
import com.coui.animatekit.core.property.SingleProperty;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ViewProperties {
    public static final ViewProperties INSTANCE = new ViewProperties();
    private static final SingleProperty ALPHA = new ViewProperties$ALPHA$1("alpha");
    private static final ComboProperties SCALE = new ViewProperties$SCALE$1(SurfaceAnimValueHolder.PROPERTY_SCALE, 2);
    private static final SingleProperty SCALE_X = new ViewProperties$SCALE_X$1(MultiAnimViewDelegate.PROPERTY_SCALE_X);
    private static final SingleProperty SCALE_Y = new ViewProperties$SCALE_Y$1(MultiAnimViewDelegate.PROPERTY_SCALE_Y);
    private static final SingleProperty TRANSLATION_X = new ViewProperties$TRANSLATION_X$1(MultiAnimViewDelegate.PROPERTY_TRANSLATION_X);
    private static final SingleProperty TRANSLATION_Y = new ViewProperties$TRANSLATION_Y$1(MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y);
    private static final SingleProperty POS_X = new ViewProperties$POS_X$1(SurfaceAnimValueHolder.PROPERTY_X);
    private static final SingleProperty POS_Y = new ViewProperties$POS_Y$1(SurfaceAnimValueHolder.PROPERTY_Y);
    private static final SingleProperty SCROLL_X = new ViewProperties$SCROLL_X$1("scrollX");
    private static final SingleProperty SCROLL_Y = new ViewProperties$SCROLL_Y$1("scrollY");
    private static final SingleProperty TRANSLATION_Z = new ViewProperties$TRANSLATION_Z$1("translationZ");
    private static final SingleProperty ROTATION = new ViewProperties$ROTATION$1("rotation");

    public final SingleProperty getALPHA() {
        return ALPHA;
    }

    public final SingleProperty getPOS_X() {
        return POS_X;
    }

    public final SingleProperty getPOS_Y() {
        return POS_Y;
    }

    public final SingleProperty getROTATION() {
        return ROTATION;
    }

    public final ComboProperties getSCALE() {
        return SCALE;
    }

    public final SingleProperty getSCALE_X() {
        return SCALE_X;
    }

    public final SingleProperty getSCALE_Y() {
        return SCALE_Y;
    }

    public final SingleProperty getSCROLL_X() {
        return SCROLL_X;
    }

    public final SingleProperty getSCROLL_Y() {
        return SCROLL_Y;
    }

    public final SingleProperty getTRANSLATION_X() {
        return TRANSLATION_X;
    }

    public final SingleProperty getTRANSLATION_Y() {
        return TRANSLATION_Y;
    }

    public final SingleProperty getTRANSLATION_Z() {
        return TRANSLATION_Z;
    }
}
