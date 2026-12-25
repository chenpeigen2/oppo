package com.oplus.systemui.plugins.qs.customize.view.tile;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSThreeStageLayout$announceCurrentMode$1 implements Runnable {
    public /* synthetic */ View $host;
    public /* synthetic */ String $text;

    @Override // java.lang.Runnable
    public final void run() {
        this.$host.announceForAccessibility(this.$text);
    }
}
