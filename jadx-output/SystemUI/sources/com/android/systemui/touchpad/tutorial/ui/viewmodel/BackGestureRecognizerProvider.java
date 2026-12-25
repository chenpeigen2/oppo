package com.android.systemui.touchpad.tutorial.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BackGestureRecognizerProvider implements GestureRecognizerProvider {
    private final Flow recognizer;
    private final TouchpadGestureResources resources;

    public BackGestureRecognizerProvider(TouchpadGestureResources touchpadGestureResources) {
        this.resources = touchpadGestureResources;
        Flow flowDistanceThreshold = touchpadGestureResources.distanceThreshold();
        BackGestureRecognizerProvider$special$$inlined$map$1 backGestureRecognizerProvider$special$$inlined$map$1 = new BackGestureRecognizerProvider$special$$inlined$map$1();
        backGestureRecognizerProvider$special$$inlined$map$1.$this_unsafeTransform$inlined = flowDistanceThreshold;
        VarHandle.storeStoreFence();
        this.recognizer = backGestureRecognizerProvider$special$$inlined$map$1;
    }

    @Override // com.android.systemui.touchpad.tutorial.ui.viewmodel.GestureRecognizerProvider
    public Flow getRecognizer() {
        return this.recognizer;
    }

    public final TouchpadGestureResources getResources() {
        return this.resources;
    }
}
