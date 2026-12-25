package com.oplus.systemui.notification.lockscreen.statemanager;

import android.util.Property;
import androidx.collection.ArraySet;
import com.android.systemui.statusbar.notification.stack.AnimationFilter;
import com.oplus.systemui.statusbar.notification.stack.OplusExpandableViewStateExImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ICardControlKt {
    public static final AnimationFilter getFilter() {
        AnimationFilter animationFilter = new AnimationFilter();
        animationFilter.animateAlpha = true;
        animationFilter.animateHideSensitive = true;
        animationFilter.animateHeight = true;
        animationFilter.animateTopInset = true;
        animationFilter.animateY = true;
        animationFilter.animateZ = true;
        animationFilter.animateScale();
        OplusExpandableViewStateExImpl.Companion companion = OplusExpandableViewStateExImpl.Companion;
        Property property = companion.getCLIP_WIDTH_PROPERTY().getProperty();
        ArraySet arraySet = animationFilter.mAnimatedProperties;
        arraySet.add(property);
        arraySet.add(companion.getBLUR_RADIO_PROPERTY().getProperty());
        arraySet.add(companion.getANIMATION_CORNER_RADIUS_PROPERTY().getProperty());
        arraySet.add(companion.getANIMATION_CAPSULE_PROGRESS_PROPERTY().getProperty());
        arraySet.add(companion.getANIMATION_IMMERSIVE_PROGRESS_PROPERTY().getProperty());
        animationFilter.hasDelays = true;
        return animationFilter;
    }
}
