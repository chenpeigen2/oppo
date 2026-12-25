package com.android.systemui.log.echo;

import kotlin.text.Regex;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class LogcatEchoTrackerCommandKt {
    private static final Regex OVERRIDE_PATTERN = new Regex("([^:]+):(.*)");
}
