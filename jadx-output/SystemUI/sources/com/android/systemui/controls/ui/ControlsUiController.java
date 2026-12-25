package com.android.systemui.controls.ui;

import android.content.ComponentName;
import android.content.Context;
import android.service.controls.Control;
import android.view.ViewGroup;
import com.android.systemui.controls.controller.StructureInfo;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ControlsUiController {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String EXIT_TO_DREAM = "extra_exit_to_dream";
    public static final String EXTRA_ANIMATE = "extra_animate";
    public static final String TAG = "ControlsUiController";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String EXIT_TO_DREAM = "extra_exit_to_dream";
        public static final String EXTRA_ANIMATE = "extra_animate";
        public static final String TAG = "ControlsUiController";
    }

    SelectedItem getPreferredSelectedItem(List<StructureInfo> list);

    void hide(ViewGroup viewGroup);

    void onActionResponse(ComponentName componentName, String str, int i);

    void onRefreshState(ComponentName componentName, List<Control> list);

    Class<?> resolveActivity();

    void show(ViewGroup viewGroup, Runnable runnable, Context context);
}
