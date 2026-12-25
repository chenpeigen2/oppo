package com.android.wm.shell.bubbles;

import com.android.wm.shell.R;
import com.android.wm.shell.shared.bubbles.DismissView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DismissViewUtils {
    private static final DismissView.Config defaultConfig = new DismissView.Config(R.id.dismiss_view, com.android.wm.shell.shared.R.dimen.floating_dismiss_background_size, com.android.wm.shell.shared.R.dimen.floating_dismiss_icon_size, R.dimen.floating_dismiss_bottom_margin, R.dimen.floating_dismiss_gradient_height, android.R.color.system_neutral1_900, com.android.wm.shell.shared.R.drawable.floating_dismiss_background, com.android.wm.shell.shared.R.drawable.floating_dismiss_ic_close, R.color.bubble_dismiss_normal, R.color.bubble_dismiss_in_target, R.dimen.dismiss_circle_small, true);

    public static final void setup(DismissView dismissView) {
        dismissView.setup(defaultConfig);
    }

    public static final void setupWithMarginIgnoringNavBarInset(DismissView dismissView, int i) {
        dismissView.setup(DismissView.Config.copy$default(defaultConfig, 0, 0, 0, i, 0, 0, 0, 0, 0, 0, 0, false, 2039, null));
    }
}
