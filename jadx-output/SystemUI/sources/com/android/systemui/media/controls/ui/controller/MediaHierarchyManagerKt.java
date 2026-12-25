package com.android.systemui.media.controls.ui.controller;

import android.graphics.Rect;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class MediaHierarchyManagerKt {
    private static final Rect EMPTY_RECT = new Rect();
    private static final String TAG = "MediaHierarchyManager";

    public static final boolean isShownNotFaded(View view) {
        Object parent;
        while (view.getVisibility() == 0 && view.getAlpha() != 0.0f && (parent = view.getParent()) != null) {
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
        }
        return false;
    }
}
