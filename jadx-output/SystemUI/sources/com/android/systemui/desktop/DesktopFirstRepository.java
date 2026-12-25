package com.android.systemui.desktop;

import com.android.wm.shell.desktopmode.api.DesktopMode;
import com.android.wm.shell.shared.desktopmode.DesktopFirstListener;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DesktopFirstRepository implements DesktopFirstListener {
    private final Map<Integer, Boolean> _isDisplayDesktopFirst = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.desktop.DesktopFirstRepository$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Consumer {
        public /* synthetic */ Optional $desktopMode;
        public /* synthetic */ DesktopFirstRepository this$0;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            ((DesktopMode) this.$desktopMode.get()).registerDesktopFirstListener(this.this$0);
        }
    }

    public DesktopFirstRepository(Optional<DesktopMode> optional) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$desktopMode = optional;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        optional.ifPresent(anonymousClass1);
    }

    public final boolean isDisplayDesktopFirst(int i) {
        return Intrinsics.areEqual(this._isDisplayDesktopFirst.get(Integer.valueOf(i)), Boolean.TRUE);
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopFirstListener
    public final void onStateChanged(int i, boolean z) {
        this._isDisplayDesktopFirst.put(Integer.valueOf(i), Boolean.valueOf(z));
    }
}
