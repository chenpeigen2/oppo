package com.android.systemui.qs.pipeline.domain.interactor;

import android.content.Context;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.accessibility.data.repository.AccessibilityQsShortcutsRepository;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AccessibilityTilesInteractor {
    private final AccessibilityQsShortcutsRepository a11yQsShortcutsRepository;
    private final CoroutineDispatcher backgroundDispatcher;
    private final AtomicBoolean initialized = new AtomicBoolean(false);
    private final CoroutineScope scope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Data {
        private final List<TileSpec> currentTileSpecs;
        private final Context userContext;

        /* JADX WARN: Multi-variable type inference failed */
        public Data(List<? extends TileSpec> list, Context context) {
            this.currentTileSpecs = list;
            this.userContext = context;
        }

        public final List<TileSpec> component1() {
            return this.currentTileSpecs;
        }

        public final Context component2() {
            return this.userContext;
        }

        public final Data copy(List<? extends TileSpec> list, Context context) {
            return new Data(list, context);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return Intrinsics.areEqual(this.currentTileSpecs, data.currentTileSpecs) && Intrinsics.areEqual(this.userContext, data.userContext);
        }

        public final List<TileSpec> getCurrentTileSpecs() {
            return this.currentTileSpecs;
        }

        public final Context getUserContext() {
            return this.userContext;
        }

        public final int hashCode() {
            return this.userContext.hashCode() + (this.currentTileSpecs.hashCode() * 31);
        }

        public String toString() {
            return "Data(currentTileSpecs=" + this.currentTileSpecs + ", userContext=" + this.userContext + ")";
        }
    }

    public AccessibilityTilesInteractor(AccessibilityQsShortcutsRepository accessibilityQsShortcutsRepository, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope) {
        this.a11yQsShortcutsRepository = accessibilityQsShortcutsRepository;
        this.backgroundDispatcher = coroutineDispatcher;
        this.scope = coroutineScope;
    }

    public final void init(CurrentTilesInteractor currentTilesInteractor) {
        if (this.initialized.compareAndSet(false, true)) {
            CoroutineTracingKt.launchTraced$default(this.scope, null, this.backgroundDispatcher, null, new AccessibilityTilesInteractor$startObservingTiles$1(currentTilesInteractor, this, null), 5);
        }
    }
}
