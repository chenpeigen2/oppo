package com.android.systemui.scene.shared.model;

import com.android.compose.animation.scene.TransitionKey;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TransitionKeys {
    public static final TransitionKeys INSTANCE = new TransitionKeys();
    private static final TransitionKey ToAlwaysOnDisplay = new TransitionKey("ToAlwaysOnDisplay");
    private static final TransitionKey ToSplitShade = new TransitionKey("ToSplitShade");
    private static final TransitionKey SlightlyFasterShadeTransition = new TransitionKey("SlightlyFasterShadeTransition");
    private static final TransitionKey Instant = new TransitionKey("Instant");
    private static final TransitionKey SystemCommunalTransition = new TransitionKey("SystemCommunalTransition");
    private static final TransitionKey SwipeUpToGone = new TransitionKey("SwipeUpToGone");

    public final TransitionKey getInstant() {
        return Instant;
    }

    public final TransitionKey getSlightlyFasterShadeTransition() {
        return SlightlyFasterShadeTransition;
    }

    public final TransitionKey getSwipeUpToGone() {
        return SwipeUpToGone;
    }

    public final TransitionKey getSystemCommunalTransition() {
        return SystemCommunalTransition;
    }

    public final TransitionKey getToAlwaysOnDisplay() {
        return ToAlwaysOnDisplay;
    }

    public final TransitionKey getToSplitShade() {
        return ToSplitShade;
    }
}
