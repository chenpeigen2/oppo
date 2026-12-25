package com.coui.appcompat.animation.blendanimation;

import android.view.View;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class COUIProperty extends FloatPropertyCompat {
    public final float mMinVisibleChange;

    static {
        final int i = 0;
        new COUIProperty(MultiAnimViewDelegate.PROPERTY_TRANSLATION_X) { // from class: com.coui.appcompat.animation.blendanimation.COUIProperty.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getX();
                    case 2:
                        return ((View) obj).getY();
                    case 3:
                        return ((View) obj).getZ();
                    case 4:
                        return ((View) obj).getAlpha();
                    case 5:
                        return ((View) obj).getScrollX();
                    case 6:
                        return ((View) obj).getScrollY();
                    case 7:
                        return ((View) obj).getTranslationY();
                    case 8:
                        return ((View) obj).getTranslationZ();
                    case 9:
                        return ((View) obj).getScaleX();
                    case 10:
                        return ((View) obj).getScaleX();
                    case 11:
                        return ((View) obj).getScaleY();
                    case 12:
                        return ((View) obj).getRotation();
                    case 13:
                        return ((View) obj).getRotationX();
                    default:
                        return ((View) obj).getRotationY();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setX(f);
                        break;
                    case 2:
                        ((View) obj).setY(f);
                        break;
                    case 3:
                        ((View) obj).setZ(f);
                        break;
                    case 4:
                        ((View) obj).setAlpha(f);
                        break;
                    case 5:
                        ((View) obj).setScrollX((int) f);
                        break;
                    case 6:
                        ((View) obj).setScrollY((int) f);
                        break;
                    case 7:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 8:
                        ((View) obj).setTranslationZ(f);
                        break;
                    case 9:
                        ((View) obj).setScaleX(f);
                        break;
                    case 10:
                        View view = (View) obj;
                        view.setScaleX(f);
                        view.setScaleY(f);
                        break;
                    case 11:
                        ((View) obj).setScaleY(f);
                        break;
                    case 12:
                        ((View) obj).setRotation(f);
                        break;
                    case 13:
                        ((View) obj).setRotationX(f);
                        break;
                    default:
                        ((View) obj).setRotationY(f);
                        break;
                }
            }
        };
        final int i2 = 7;
        new COUIProperty(MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y) { // from class: com.coui.appcompat.animation.blendanimation.COUIProperty.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i2) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getX();
                    case 2:
                        return ((View) obj).getY();
                    case 3:
                        return ((View) obj).getZ();
                    case 4:
                        return ((View) obj).getAlpha();
                    case 5:
                        return ((View) obj).getScrollX();
                    case 6:
                        return ((View) obj).getScrollY();
                    case 7:
                        return ((View) obj).getTranslationY();
                    case 8:
                        return ((View) obj).getTranslationZ();
                    case 9:
                        return ((View) obj).getScaleX();
                    case 10:
                        return ((View) obj).getScaleX();
                    case 11:
                        return ((View) obj).getScaleY();
                    case 12:
                        return ((View) obj).getRotation();
                    case 13:
                        return ((View) obj).getRotationX();
                    default:
                        return ((View) obj).getRotationY();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i2) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setX(f);
                        break;
                    case 2:
                        ((View) obj).setY(f);
                        break;
                    case 3:
                        ((View) obj).setZ(f);
                        break;
                    case 4:
                        ((View) obj).setAlpha(f);
                        break;
                    case 5:
                        ((View) obj).setScrollX((int) f);
                        break;
                    case 6:
                        ((View) obj).setScrollY((int) f);
                        break;
                    case 7:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 8:
                        ((View) obj).setTranslationZ(f);
                        break;
                    case 9:
                        ((View) obj).setScaleX(f);
                        break;
                    case 10:
                        View view = (View) obj;
                        view.setScaleX(f);
                        view.setScaleY(f);
                        break;
                    case 11:
                        ((View) obj).setScaleY(f);
                        break;
                    case 12:
                        ((View) obj).setRotation(f);
                        break;
                    case 13:
                        ((View) obj).setRotationX(f);
                        break;
                    default:
                        ((View) obj).setRotationY(f);
                        break;
                }
            }
        };
        final int i3 = 8;
        new COUIProperty("translationZ") { // from class: com.coui.appcompat.animation.blendanimation.COUIProperty.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i3) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getX();
                    case 2:
                        return ((View) obj).getY();
                    case 3:
                        return ((View) obj).getZ();
                    case 4:
                        return ((View) obj).getAlpha();
                    case 5:
                        return ((View) obj).getScrollX();
                    case 6:
                        return ((View) obj).getScrollY();
                    case 7:
                        return ((View) obj).getTranslationY();
                    case 8:
                        return ((View) obj).getTranslationZ();
                    case 9:
                        return ((View) obj).getScaleX();
                    case 10:
                        return ((View) obj).getScaleX();
                    case 11:
                        return ((View) obj).getScaleY();
                    case 12:
                        return ((View) obj).getRotation();
                    case 13:
                        return ((View) obj).getRotationX();
                    default:
                        return ((View) obj).getRotationY();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i3) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setX(f);
                        break;
                    case 2:
                        ((View) obj).setY(f);
                        break;
                    case 3:
                        ((View) obj).setZ(f);
                        break;
                    case 4:
                        ((View) obj).setAlpha(f);
                        break;
                    case 5:
                        ((View) obj).setScrollX((int) f);
                        break;
                    case 6:
                        ((View) obj).setScrollY((int) f);
                        break;
                    case 7:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 8:
                        ((View) obj).setTranslationZ(f);
                        break;
                    case 9:
                        ((View) obj).setScaleX(f);
                        break;
                    case 10:
                        View view = (View) obj;
                        view.setScaleX(f);
                        view.setScaleY(f);
                        break;
                    case 11:
                        ((View) obj).setScaleY(f);
                        break;
                    case 12:
                        ((View) obj).setRotation(f);
                        break;
                    case 13:
                        ((View) obj).setRotationX(f);
                        break;
                    default:
                        ((View) obj).setRotationY(f);
                        break;
                }
            }
        };
        final int i4 = 9;
        new COUIProperty(MultiAnimViewDelegate.PROPERTY_SCALE_X) { // from class: com.coui.appcompat.animation.blendanimation.COUIProperty.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i4) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getX();
                    case 2:
                        return ((View) obj).getY();
                    case 3:
                        return ((View) obj).getZ();
                    case 4:
                        return ((View) obj).getAlpha();
                    case 5:
                        return ((View) obj).getScrollX();
                    case 6:
                        return ((View) obj).getScrollY();
                    case 7:
                        return ((View) obj).getTranslationY();
                    case 8:
                        return ((View) obj).getTranslationZ();
                    case 9:
                        return ((View) obj).getScaleX();
                    case 10:
                        return ((View) obj).getScaleX();
                    case 11:
                        return ((View) obj).getScaleY();
                    case 12:
                        return ((View) obj).getRotation();
                    case 13:
                        return ((View) obj).getRotationX();
                    default:
                        return ((View) obj).getRotationY();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i4) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setX(f);
                        break;
                    case 2:
                        ((View) obj).setY(f);
                        break;
                    case 3:
                        ((View) obj).setZ(f);
                        break;
                    case 4:
                        ((View) obj).setAlpha(f);
                        break;
                    case 5:
                        ((View) obj).setScrollX((int) f);
                        break;
                    case 6:
                        ((View) obj).setScrollY((int) f);
                        break;
                    case 7:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 8:
                        ((View) obj).setTranslationZ(f);
                        break;
                    case 9:
                        ((View) obj).setScaleX(f);
                        break;
                    case 10:
                        View view = (View) obj;
                        view.setScaleX(f);
                        view.setScaleY(f);
                        break;
                    case 11:
                        ((View) obj).setScaleY(f);
                        break;
                    case 12:
                        ((View) obj).setRotation(f);
                        break;
                    case 13:
                        ((View) obj).setRotationX(f);
                        break;
                    default:
                        ((View) obj).setRotationY(f);
                        break;
                }
            }
        };
        final int i5 = 10;
        new COUIProperty(SurfaceAnimValueHolder.PROPERTY_SCALE) { // from class: com.coui.appcompat.animation.blendanimation.COUIProperty.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i5) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getX();
                    case 2:
                        return ((View) obj).getY();
                    case 3:
                        return ((View) obj).getZ();
                    case 4:
                        return ((View) obj).getAlpha();
                    case 5:
                        return ((View) obj).getScrollX();
                    case 6:
                        return ((View) obj).getScrollY();
                    case 7:
                        return ((View) obj).getTranslationY();
                    case 8:
                        return ((View) obj).getTranslationZ();
                    case 9:
                        return ((View) obj).getScaleX();
                    case 10:
                        return ((View) obj).getScaleX();
                    case 11:
                        return ((View) obj).getScaleY();
                    case 12:
                        return ((View) obj).getRotation();
                    case 13:
                        return ((View) obj).getRotationX();
                    default:
                        return ((View) obj).getRotationY();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i5) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setX(f);
                        break;
                    case 2:
                        ((View) obj).setY(f);
                        break;
                    case 3:
                        ((View) obj).setZ(f);
                        break;
                    case 4:
                        ((View) obj).setAlpha(f);
                        break;
                    case 5:
                        ((View) obj).setScrollX((int) f);
                        break;
                    case 6:
                        ((View) obj).setScrollY((int) f);
                        break;
                    case 7:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 8:
                        ((View) obj).setTranslationZ(f);
                        break;
                    case 9:
                        ((View) obj).setScaleX(f);
                        break;
                    case 10:
                        View view = (View) obj;
                        view.setScaleX(f);
                        view.setScaleY(f);
                        break;
                    case 11:
                        ((View) obj).setScaleY(f);
                        break;
                    case 12:
                        ((View) obj).setRotation(f);
                        break;
                    case 13:
                        ((View) obj).setRotationX(f);
                        break;
                    default:
                        ((View) obj).setRotationY(f);
                        break;
                }
            }
        };
        final int i6 = 11;
        new COUIProperty(MultiAnimViewDelegate.PROPERTY_SCALE_Y) { // from class: com.coui.appcompat.animation.blendanimation.COUIProperty.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i6) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getX();
                    case 2:
                        return ((View) obj).getY();
                    case 3:
                        return ((View) obj).getZ();
                    case 4:
                        return ((View) obj).getAlpha();
                    case 5:
                        return ((View) obj).getScrollX();
                    case 6:
                        return ((View) obj).getScrollY();
                    case 7:
                        return ((View) obj).getTranslationY();
                    case 8:
                        return ((View) obj).getTranslationZ();
                    case 9:
                        return ((View) obj).getScaleX();
                    case 10:
                        return ((View) obj).getScaleX();
                    case 11:
                        return ((View) obj).getScaleY();
                    case 12:
                        return ((View) obj).getRotation();
                    case 13:
                        return ((View) obj).getRotationX();
                    default:
                        return ((View) obj).getRotationY();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i6) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setX(f);
                        break;
                    case 2:
                        ((View) obj).setY(f);
                        break;
                    case 3:
                        ((View) obj).setZ(f);
                        break;
                    case 4:
                        ((View) obj).setAlpha(f);
                        break;
                    case 5:
                        ((View) obj).setScrollX((int) f);
                        break;
                    case 6:
                        ((View) obj).setScrollY((int) f);
                        break;
                    case 7:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 8:
                        ((View) obj).setTranslationZ(f);
                        break;
                    case 9:
                        ((View) obj).setScaleX(f);
                        break;
                    case 10:
                        View view = (View) obj;
                        view.setScaleX(f);
                        view.setScaleY(f);
                        break;
                    case 11:
                        ((View) obj).setScaleY(f);
                        break;
                    case 12:
                        ((View) obj).setRotation(f);
                        break;
                    case 13:
                        ((View) obj).setRotationX(f);
                        break;
                    default:
                        ((View) obj).setRotationY(f);
                        break;
                }
            }
        };
        final int i7 = 12;
        new COUIProperty("rotation") { // from class: com.coui.appcompat.animation.blendanimation.COUIProperty.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i7) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getX();
                    case 2:
                        return ((View) obj).getY();
                    case 3:
                        return ((View) obj).getZ();
                    case 4:
                        return ((View) obj).getAlpha();
                    case 5:
                        return ((View) obj).getScrollX();
                    case 6:
                        return ((View) obj).getScrollY();
                    case 7:
                        return ((View) obj).getTranslationY();
                    case 8:
                        return ((View) obj).getTranslationZ();
                    case 9:
                        return ((View) obj).getScaleX();
                    case 10:
                        return ((View) obj).getScaleX();
                    case 11:
                        return ((View) obj).getScaleY();
                    case 12:
                        return ((View) obj).getRotation();
                    case 13:
                        return ((View) obj).getRotationX();
                    default:
                        return ((View) obj).getRotationY();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i7) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setX(f);
                        break;
                    case 2:
                        ((View) obj).setY(f);
                        break;
                    case 3:
                        ((View) obj).setZ(f);
                        break;
                    case 4:
                        ((View) obj).setAlpha(f);
                        break;
                    case 5:
                        ((View) obj).setScrollX((int) f);
                        break;
                    case 6:
                        ((View) obj).setScrollY((int) f);
                        break;
                    case 7:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 8:
                        ((View) obj).setTranslationZ(f);
                        break;
                    case 9:
                        ((View) obj).setScaleX(f);
                        break;
                    case 10:
                        View view = (View) obj;
                        view.setScaleX(f);
                        view.setScaleY(f);
                        break;
                    case 11:
                        ((View) obj).setScaleY(f);
                        break;
                    case 12:
                        ((View) obj).setRotation(f);
                        break;
                    case 13:
                        ((View) obj).setRotationX(f);
                        break;
                    default:
                        ((View) obj).setRotationY(f);
                        break;
                }
            }
        };
        final int i8 = 13;
        new COUIProperty("rotationX") { // from class: com.coui.appcompat.animation.blendanimation.COUIProperty.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i8) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getX();
                    case 2:
                        return ((View) obj).getY();
                    case 3:
                        return ((View) obj).getZ();
                    case 4:
                        return ((View) obj).getAlpha();
                    case 5:
                        return ((View) obj).getScrollX();
                    case 6:
                        return ((View) obj).getScrollY();
                    case 7:
                        return ((View) obj).getTranslationY();
                    case 8:
                        return ((View) obj).getTranslationZ();
                    case 9:
                        return ((View) obj).getScaleX();
                    case 10:
                        return ((View) obj).getScaleX();
                    case 11:
                        return ((View) obj).getScaleY();
                    case 12:
                        return ((View) obj).getRotation();
                    case 13:
                        return ((View) obj).getRotationX();
                    default:
                        return ((View) obj).getRotationY();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i8) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setX(f);
                        break;
                    case 2:
                        ((View) obj).setY(f);
                        break;
                    case 3:
                        ((View) obj).setZ(f);
                        break;
                    case 4:
                        ((View) obj).setAlpha(f);
                        break;
                    case 5:
                        ((View) obj).setScrollX((int) f);
                        break;
                    case 6:
                        ((View) obj).setScrollY((int) f);
                        break;
                    case 7:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 8:
                        ((View) obj).setTranslationZ(f);
                        break;
                    case 9:
                        ((View) obj).setScaleX(f);
                        break;
                    case 10:
                        View view = (View) obj;
                        view.setScaleX(f);
                        view.setScaleY(f);
                        break;
                    case 11:
                        ((View) obj).setScaleY(f);
                        break;
                    case 12:
                        ((View) obj).setRotation(f);
                        break;
                    case 13:
                        ((View) obj).setRotationX(f);
                        break;
                    default:
                        ((View) obj).setRotationY(f);
                        break;
                }
            }
        };
        final int i9 = 14;
        new COUIProperty("rotationY") { // from class: com.coui.appcompat.animation.blendanimation.COUIProperty.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i9) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getX();
                    case 2:
                        return ((View) obj).getY();
                    case 3:
                        return ((View) obj).getZ();
                    case 4:
                        return ((View) obj).getAlpha();
                    case 5:
                        return ((View) obj).getScrollX();
                    case 6:
                        return ((View) obj).getScrollY();
                    case 7:
                        return ((View) obj).getTranslationY();
                    case 8:
                        return ((View) obj).getTranslationZ();
                    case 9:
                        return ((View) obj).getScaleX();
                    case 10:
                        return ((View) obj).getScaleX();
                    case 11:
                        return ((View) obj).getScaleY();
                    case 12:
                        return ((View) obj).getRotation();
                    case 13:
                        return ((View) obj).getRotationX();
                    default:
                        return ((View) obj).getRotationY();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i9) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setX(f);
                        break;
                    case 2:
                        ((View) obj).setY(f);
                        break;
                    case 3:
                        ((View) obj).setZ(f);
                        break;
                    case 4:
                        ((View) obj).setAlpha(f);
                        break;
                    case 5:
                        ((View) obj).setScrollX((int) f);
                        break;
                    case 6:
                        ((View) obj).setScrollY((int) f);
                        break;
                    case 7:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 8:
                        ((View) obj).setTranslationZ(f);
                        break;
                    case 9:
                        ((View) obj).setScaleX(f);
                        break;
                    case 10:
                        View view = (View) obj;
                        view.setScaleX(f);
                        view.setScaleY(f);
                        break;
                    case 11:
                        ((View) obj).setScaleY(f);
                        break;
                    case 12:
                        ((View) obj).setRotation(f);
                        break;
                    case 13:
                        ((View) obj).setRotationX(f);
                        break;
                    default:
                        ((View) obj).setRotationY(f);
                        break;
                }
            }
        };
        final int i10 = 1;
        new COUIProperty(SurfaceAnimValueHolder.PROPERTY_X) { // from class: com.coui.appcompat.animation.blendanimation.COUIProperty.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i10) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getX();
                    case 2:
                        return ((View) obj).getY();
                    case 3:
                        return ((View) obj).getZ();
                    case 4:
                        return ((View) obj).getAlpha();
                    case 5:
                        return ((View) obj).getScrollX();
                    case 6:
                        return ((View) obj).getScrollY();
                    case 7:
                        return ((View) obj).getTranslationY();
                    case 8:
                        return ((View) obj).getTranslationZ();
                    case 9:
                        return ((View) obj).getScaleX();
                    case 10:
                        return ((View) obj).getScaleX();
                    case 11:
                        return ((View) obj).getScaleY();
                    case 12:
                        return ((View) obj).getRotation();
                    case 13:
                        return ((View) obj).getRotationX();
                    default:
                        return ((View) obj).getRotationY();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i10) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setX(f);
                        break;
                    case 2:
                        ((View) obj).setY(f);
                        break;
                    case 3:
                        ((View) obj).setZ(f);
                        break;
                    case 4:
                        ((View) obj).setAlpha(f);
                        break;
                    case 5:
                        ((View) obj).setScrollX((int) f);
                        break;
                    case 6:
                        ((View) obj).setScrollY((int) f);
                        break;
                    case 7:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 8:
                        ((View) obj).setTranslationZ(f);
                        break;
                    case 9:
                        ((View) obj).setScaleX(f);
                        break;
                    case 10:
                        View view = (View) obj;
                        view.setScaleX(f);
                        view.setScaleY(f);
                        break;
                    case 11:
                        ((View) obj).setScaleY(f);
                        break;
                    case 12:
                        ((View) obj).setRotation(f);
                        break;
                    case 13:
                        ((View) obj).setRotationX(f);
                        break;
                    default:
                        ((View) obj).setRotationY(f);
                        break;
                }
            }
        };
        final int i11 = 2;
        new COUIProperty(SurfaceAnimValueHolder.PROPERTY_Y) { // from class: com.coui.appcompat.animation.blendanimation.COUIProperty.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i11) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getX();
                    case 2:
                        return ((View) obj).getY();
                    case 3:
                        return ((View) obj).getZ();
                    case 4:
                        return ((View) obj).getAlpha();
                    case 5:
                        return ((View) obj).getScrollX();
                    case 6:
                        return ((View) obj).getScrollY();
                    case 7:
                        return ((View) obj).getTranslationY();
                    case 8:
                        return ((View) obj).getTranslationZ();
                    case 9:
                        return ((View) obj).getScaleX();
                    case 10:
                        return ((View) obj).getScaleX();
                    case 11:
                        return ((View) obj).getScaleY();
                    case 12:
                        return ((View) obj).getRotation();
                    case 13:
                        return ((View) obj).getRotationX();
                    default:
                        return ((View) obj).getRotationY();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i11) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setX(f);
                        break;
                    case 2:
                        ((View) obj).setY(f);
                        break;
                    case 3:
                        ((View) obj).setZ(f);
                        break;
                    case 4:
                        ((View) obj).setAlpha(f);
                        break;
                    case 5:
                        ((View) obj).setScrollX((int) f);
                        break;
                    case 6:
                        ((View) obj).setScrollY((int) f);
                        break;
                    case 7:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 8:
                        ((View) obj).setTranslationZ(f);
                        break;
                    case 9:
                        ((View) obj).setScaleX(f);
                        break;
                    case 10:
                        View view = (View) obj;
                        view.setScaleX(f);
                        view.setScaleY(f);
                        break;
                    case 11:
                        ((View) obj).setScaleY(f);
                        break;
                    case 12:
                        ((View) obj).setRotation(f);
                        break;
                    case 13:
                        ((View) obj).setRotationX(f);
                        break;
                    default:
                        ((View) obj).setRotationY(f);
                        break;
                }
            }
        };
        final int i12 = 3;
        new COUIProperty("z") { // from class: com.coui.appcompat.animation.blendanimation.COUIProperty.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i12) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getX();
                    case 2:
                        return ((View) obj).getY();
                    case 3:
                        return ((View) obj).getZ();
                    case 4:
                        return ((View) obj).getAlpha();
                    case 5:
                        return ((View) obj).getScrollX();
                    case 6:
                        return ((View) obj).getScrollY();
                    case 7:
                        return ((View) obj).getTranslationY();
                    case 8:
                        return ((View) obj).getTranslationZ();
                    case 9:
                        return ((View) obj).getScaleX();
                    case 10:
                        return ((View) obj).getScaleX();
                    case 11:
                        return ((View) obj).getScaleY();
                    case 12:
                        return ((View) obj).getRotation();
                    case 13:
                        return ((View) obj).getRotationX();
                    default:
                        return ((View) obj).getRotationY();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i12) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setX(f);
                        break;
                    case 2:
                        ((View) obj).setY(f);
                        break;
                    case 3:
                        ((View) obj).setZ(f);
                        break;
                    case 4:
                        ((View) obj).setAlpha(f);
                        break;
                    case 5:
                        ((View) obj).setScrollX((int) f);
                        break;
                    case 6:
                        ((View) obj).setScrollY((int) f);
                        break;
                    case 7:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 8:
                        ((View) obj).setTranslationZ(f);
                        break;
                    case 9:
                        ((View) obj).setScaleX(f);
                        break;
                    case 10:
                        View view = (View) obj;
                        view.setScaleX(f);
                        view.setScaleY(f);
                        break;
                    case 11:
                        ((View) obj).setScaleY(f);
                        break;
                    case 12:
                        ((View) obj).setRotation(f);
                        break;
                    case 13:
                        ((View) obj).setRotationX(f);
                        break;
                    default:
                        ((View) obj).setRotationY(f);
                        break;
                }
            }
        };
        final int i13 = 4;
        new COUIProperty("alpha") { // from class: com.coui.appcompat.animation.blendanimation.COUIProperty.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i13) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getX();
                    case 2:
                        return ((View) obj).getY();
                    case 3:
                        return ((View) obj).getZ();
                    case 4:
                        return ((View) obj).getAlpha();
                    case 5:
                        return ((View) obj).getScrollX();
                    case 6:
                        return ((View) obj).getScrollY();
                    case 7:
                        return ((View) obj).getTranslationY();
                    case 8:
                        return ((View) obj).getTranslationZ();
                    case 9:
                        return ((View) obj).getScaleX();
                    case 10:
                        return ((View) obj).getScaleX();
                    case 11:
                        return ((View) obj).getScaleY();
                    case 12:
                        return ((View) obj).getRotation();
                    case 13:
                        return ((View) obj).getRotationX();
                    default:
                        return ((View) obj).getRotationY();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i13) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setX(f);
                        break;
                    case 2:
                        ((View) obj).setY(f);
                        break;
                    case 3:
                        ((View) obj).setZ(f);
                        break;
                    case 4:
                        ((View) obj).setAlpha(f);
                        break;
                    case 5:
                        ((View) obj).setScrollX((int) f);
                        break;
                    case 6:
                        ((View) obj).setScrollY((int) f);
                        break;
                    case 7:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 8:
                        ((View) obj).setTranslationZ(f);
                        break;
                    case 9:
                        ((View) obj).setScaleX(f);
                        break;
                    case 10:
                        View view = (View) obj;
                        view.setScaleX(f);
                        view.setScaleY(f);
                        break;
                    case 11:
                        ((View) obj).setScaleY(f);
                        break;
                    case 12:
                        ((View) obj).setRotation(f);
                        break;
                    case 13:
                        ((View) obj).setRotationX(f);
                        break;
                    default:
                        ((View) obj).setRotationY(f);
                        break;
                }
            }
        };
        final int i14 = 5;
        new COUIProperty("scrollX") { // from class: com.coui.appcompat.animation.blendanimation.COUIProperty.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i14) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getX();
                    case 2:
                        return ((View) obj).getY();
                    case 3:
                        return ((View) obj).getZ();
                    case 4:
                        return ((View) obj).getAlpha();
                    case 5:
                        return ((View) obj).getScrollX();
                    case 6:
                        return ((View) obj).getScrollY();
                    case 7:
                        return ((View) obj).getTranslationY();
                    case 8:
                        return ((View) obj).getTranslationZ();
                    case 9:
                        return ((View) obj).getScaleX();
                    case 10:
                        return ((View) obj).getScaleX();
                    case 11:
                        return ((View) obj).getScaleY();
                    case 12:
                        return ((View) obj).getRotation();
                    case 13:
                        return ((View) obj).getRotationX();
                    default:
                        return ((View) obj).getRotationY();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i14) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setX(f);
                        break;
                    case 2:
                        ((View) obj).setY(f);
                        break;
                    case 3:
                        ((View) obj).setZ(f);
                        break;
                    case 4:
                        ((View) obj).setAlpha(f);
                        break;
                    case 5:
                        ((View) obj).setScrollX((int) f);
                        break;
                    case 6:
                        ((View) obj).setScrollY((int) f);
                        break;
                    case 7:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 8:
                        ((View) obj).setTranslationZ(f);
                        break;
                    case 9:
                        ((View) obj).setScaleX(f);
                        break;
                    case 10:
                        View view = (View) obj;
                        view.setScaleX(f);
                        view.setScaleY(f);
                        break;
                    case 11:
                        ((View) obj).setScaleY(f);
                        break;
                    case 12:
                        ((View) obj).setRotation(f);
                        break;
                    case 13:
                        ((View) obj).setRotationX(f);
                        break;
                    default:
                        ((View) obj).setRotationY(f);
                        break;
                }
            }
        };
        final int i15 = 6;
        new COUIProperty("scrollY") { // from class: com.coui.appcompat.animation.blendanimation.COUIProperty.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i15) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getX();
                    case 2:
                        return ((View) obj).getY();
                    case 3:
                        return ((View) obj).getZ();
                    case 4:
                        return ((View) obj).getAlpha();
                    case 5:
                        return ((View) obj).getScrollX();
                    case 6:
                        return ((View) obj).getScrollY();
                    case 7:
                        return ((View) obj).getTranslationY();
                    case 8:
                        return ((View) obj).getTranslationZ();
                    case 9:
                        return ((View) obj).getScaleX();
                    case 10:
                        return ((View) obj).getScaleX();
                    case 11:
                        return ((View) obj).getScaleY();
                    case 12:
                        return ((View) obj).getRotation();
                    case 13:
                        return ((View) obj).getRotationX();
                    default:
                        return ((View) obj).getRotationY();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i15) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setX(f);
                        break;
                    case 2:
                        ((View) obj).setY(f);
                        break;
                    case 3:
                        ((View) obj).setZ(f);
                        break;
                    case 4:
                        ((View) obj).setAlpha(f);
                        break;
                    case 5:
                        ((View) obj).setScrollX((int) f);
                        break;
                    case 6:
                        ((View) obj).setScrollY((int) f);
                        break;
                    case 7:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 8:
                        ((View) obj).setTranslationZ(f);
                        break;
                    case 9:
                        ((View) obj).setScaleX(f);
                        break;
                    case 10:
                        View view = (View) obj;
                        view.setScaleX(f);
                        view.setScaleY(f);
                        break;
                    case 11:
                        ((View) obj).setScaleY(f);
                        break;
                    case 12:
                        ((View) obj).setRotation(f);
                        break;
                    case 13:
                        ((View) obj).setRotationX(f);
                        break;
                    default:
                        ((View) obj).setRotationY(f);
                        break;
                }
            }
        };
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public COUIProperty(String str) {
        super(str);
        this.mMinVisibleChange = 0.0f;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1249320806:
                if (str.equals("rotationX")) {
                    c = 0;
                    break;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    c = 1;
                    break;
                }
                break;
            case -1225497657:
                if (str.equals(MultiAnimViewDelegate.PROPERTY_TRANSLATION_X)) {
                    c = 2;
                    break;
                }
                break;
            case -1225497656:
                if (str.equals(MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y)) {
                    c = 3;
                    break;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    c = 4;
                    break;
                }
                break;
            case -1221029593:
                if (str.equals("height")) {
                    c = 5;
                    break;
                }
                break;
            case -908189618:
                if (str.equals(MultiAnimViewDelegate.PROPERTY_SCALE_X)) {
                    c = 6;
                    break;
                }
                break;
            case -908189617:
                if (str.equals(MultiAnimViewDelegate.PROPERTY_SCALE_Y)) {
                    c = 7;
                    break;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    c = '\b';
                    break;
                }
                break;
            case 120:
                if (str.equals(SurfaceAnimValueHolder.PROPERTY_X)) {
                    c = '\t';
                    break;
                }
                break;
            case AFConstants.ACTION_DEVICE_RECONNECT /* 121 */:
                if (str.equals(SurfaceAnimValueHolder.PROPERTY_Y)) {
                    c = '\n';
                    break;
                }
                break;
            case AFConstants.ACTION_DEVICE_INTERNAL_CONNECT /* 122 */:
                if (str.equals("z")) {
                    c = 11;
                    break;
                }
                break;
            case 3027047:
                if (str.equals("blur")) {
                    c = '\f';
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c = '\r';
                    break;
                }
                break;
            case 94842723:
                if (str.equals(LauncherMessenger.KEY_COLOR)) {
                    c = 14;
                    break;
                }
                break;
            case 109250890:
                if (str.equals(SurfaceAnimValueHolder.PROPERTY_SCALE)) {
                    c = 15;
                    break;
                }
                break;
            case 113126854:
                if (str.equals("width")) {
                    c = 16;
                    break;
                }
                break;
            case 1926689579:
                if (str.equals("scrollX")) {
                    c = 17;
                    break;
                }
                break;
            case 1926689580:
                if (str.equals("scrollY")) {
                    c = 18;
                    break;
                }
                break;
        }
        float f = 3.2552084E-4f;
        switch (c) {
            case 0:
            case 1:
            case 6:
            case 7:
            case '\b':
            case 15:
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case '\t':
            case '\n':
            case 11:
            case 16:
                f = 0.5f;
                break;
            case '\f':
            case 14:
            case 17:
            case 18:
                f = 1.0f;
                break;
            case '\r':
                f = 0.00390625f;
                break;
            default:
                f = 0.001f;
                break;
        }
        this.mMinVisibleChange = f;
    }

    public float getMinimumVisibleChange() {
        return this.mMinVisibleChange;
    }
}
