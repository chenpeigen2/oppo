package com.android.systemui.communal.shared.model;

import com.android.compose.animation.scene.TransitionKey;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalTransitionKeys {
    public static final CommunalTransitionKeys INSTANCE = new CommunalTransitionKeys();
    private static final TransitionKey SimpleFade = new TransitionKey("SimpleFade");
    private static final TransitionKey ToEditMode = new TransitionKey("ToEditMode");
    private static final TransitionKey FromEditMode = new TransitionKey("FromEditMode");
    private static final TransitionKey Swipe = new TransitionKey("Swipe");
    private static final TransitionKey FromOccluded = new TransitionKey("FromOccluded");
    private static final TransitionKey SwipeInLandscape = new TransitionKey("SwipeInLandscape");
    private static final TransitionKey SwipeUp = new TransitionKey("SwipeUp");
    private static final TransitionKey FromAod = new TransitionKey("FromAod");

    @Deprecated
    public static /* synthetic */ void getSimpleFade$annotations() {
    }

    public final TransitionKey getFromAod() {
        return FromAod;
    }

    public final TransitionKey getFromEditMode() {
        return FromEditMode;
    }

    public final TransitionKey getFromOccluded() {
        return FromOccluded;
    }

    public final TransitionKey getSimpleFade() {
        return SimpleFade;
    }

    public final TransitionKey getSwipe() {
        return Swipe;
    }

    public final TransitionKey getSwipeInLandscape() {
        return SwipeInLandscape;
    }

    public final TransitionKey getSwipeUp() {
        return SwipeUp;
    }

    public final TransitionKey getToEditMode() {
        return ToEditMode;
    }
}
