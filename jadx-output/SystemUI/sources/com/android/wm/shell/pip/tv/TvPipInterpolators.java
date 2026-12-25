package com.android.wm.shell.pip.tv;

import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class TvPipInterpolators {
    public static final Interpolator STANDARD = new PathInterpolator(0.2f, 0.1f, 0.0f, 1.0f);
    public static final Interpolator BROWSE = new PathInterpolator(0.18f, 1.0f, 0.22f, 1.0f);
    public static final Interpolator ENTER = new PathInterpolator(0.12f, 1.0f, 0.4f, 1.0f);
    public static final Interpolator EXIT = new PathInterpolator(0.4f, 1.0f, 0.12f, 1.0f);
}
