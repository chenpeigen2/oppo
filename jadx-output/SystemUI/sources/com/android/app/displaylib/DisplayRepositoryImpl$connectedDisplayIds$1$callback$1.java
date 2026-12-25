package com.android.app.displaylib;

import android.hardware.display.DisplayManager;
import android.util.Log;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DisplayRepositoryImpl$connectedDisplayIds$1$callback$1 implements DisplayManager.DisplayListener {
    public /* synthetic */ ProducerScope $$this$callbackFlow;
    public /* synthetic */ Set $connectedIds;
    public /* synthetic */ DisplayRepositoryImpl this$0;

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
    }

    public final void onDisplayConnected(int i) {
        if (DisplayRepositoryImpl.Companion.getDEBUG()) {
            Log.d("DisplayRepository", "display with id=" + i + " connected.");
        }
        this.$connectedIds.add(Integer.valueOf(i));
        MutableStateFlow mutableStateFlow = this.this$0.get_ignoredDisplayIds();
        mutableStateFlow.setValue(SetsKt___SetsKt.minus((Set<? extends Integer>) mutableStateFlow.getValue(), Integer.valueOf(i)));
        this.$$this$callbackFlow.mo11133trySendJP2dKIU(CollectionsKt___CollectionsKt.toSet(this.$connectedIds));
    }

    public final void onDisplayDisconnected(int i) {
        this.$connectedIds.remove(Integer.valueOf(i));
        if (DisplayRepositoryImpl.Companion.getDEBUG()) {
            Log.d("DisplayRepository", "display with id=" + i + " disconnected.");
        }
        MutableStateFlow mutableStateFlow = this.this$0.get_ignoredDisplayIds();
        mutableStateFlow.setValue(SetsKt___SetsKt.minus((Set<? extends Integer>) mutableStateFlow.getValue(), Integer.valueOf(i)));
        this.$$this$callbackFlow.mo11133trySendJP2dKIU(CollectionsKt___CollectionsKt.toSet(this.$connectedIds));
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
    }
}
