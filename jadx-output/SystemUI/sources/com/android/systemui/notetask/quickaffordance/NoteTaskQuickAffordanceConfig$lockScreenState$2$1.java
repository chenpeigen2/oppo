package com.android.systemui.notetask.quickaffordance;

import android.content.res.Resources;
import android.os.Build;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.notetask.LockscreenNoteTakingAvailability;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class NoteTaskQuickAffordanceConfig$lockScreenState$2$1 extends SuspendLambda implements Function5 {
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    /* synthetic */ boolean Z$3;
    boolean Z$4;
    boolean Z$5;
    int label;
    final /* synthetic */ NoteTaskQuickAffordanceConfig this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoteTaskQuickAffordanceConfig$lockScreenState$2$1(NoteTaskQuickAffordanceConfig noteTaskQuickAffordanceConfig, Continuation continuation) {
        super(5, continuation);
        this.this$0 = noteTaskQuickAffordanceConfig;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue4 = ((Boolean) obj4).booleanValue();
        NoteTaskQuickAffordanceConfig$lockScreenState$2$1 noteTaskQuickAffordanceConfig$lockScreenState$2$1 = new NoteTaskQuickAffordanceConfig$lockScreenState$2$1(this.this$0, (Continuation) obj5);
        noteTaskQuickAffordanceConfig$lockScreenState$2$1.Z$0 = zBooleanValue;
        noteTaskQuickAffordanceConfig$lockScreenState$2$1.Z$1 = zBooleanValue2;
        noteTaskQuickAffordanceConfig$lockScreenState$2$1.Z$2 = zBooleanValue3;
        noteTaskQuickAffordanceConfig$lockScreenState$2$1.Z$3 = zBooleanValue4;
        return noteTaskQuickAffordanceConfig$lockScreenState$2$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        boolean z3 = this.Z$2;
        boolean z4 = this.Z$3;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            NoteTaskQuickAffordanceConfig noteTaskQuickAffordanceConfig = this.this$0;
            boolean z5 = Build.IS_DEBUGGABLE;
            if (z5) {
                BluetoothUtils$$ExternalSyntheticOutline0.m("lockScreenState:isUserUnlocked=", noteTaskQuickAffordanceConfig.getClass().getSimpleName(), z);
            }
            NoteTaskQuickAffordanceConfig noteTaskQuickAffordanceConfig2 = this.this$0;
            if (z5) {
                BluetoothUtils$$ExternalSyntheticOutline0.m("lockScreenState:isStylusEverUsed=", noteTaskQuickAffordanceConfig2.getClass().getSimpleName(), z2);
            }
            NoteTaskQuickAffordanceConfig noteTaskQuickAffordanceConfig3 = this.this$0;
            if (z5) {
                BluetoothUtils$$ExternalSyntheticOutline0.m("lockScreenState:isConfigSelected=", noteTaskQuickAffordanceConfig3.getClass().getSimpleName(), z3);
            }
            NoteTaskQuickAffordanceConfig noteTaskQuickAffordanceConfig4 = this.this$0;
            if (z5) {
                BluetoothUtils$$ExternalSyntheticOutline0.m("lockScreenState:isDefaultNotesAppSet=", noteTaskQuickAffordanceConfig4.getClass().getSimpleName(), z4);
            }
            boolean z6 = this.this$0.context.getResources().getBoolean(R.bool.custom_lockscreen_shortcuts_enabled);
            boolean z7 = z6 ? z3 : z2;
            NoteTaskQuickAffordanceConfig noteTaskQuickAffordanceConfig5 = this.this$0;
            if (z5) {
                BluetoothUtils$$ExternalSyntheticOutline0.m("lockScreenState:isCustomLockScreenShortcutEnabled=", noteTaskQuickAffordanceConfig5.getClass().getSimpleName(), z6);
            }
            NoteTaskQuickAffordanceConfig noteTaskQuickAffordanceConfig6 = this.this$0;
            if (z5) {
                BluetoothUtils$$ExternalSyntheticOutline0.m("lockScreenState:isShortcutSelectedOrDefaultEnabled=", noteTaskQuickAffordanceConfig6.getClass().getSimpleName(), z7);
            }
            NoteTaskQuickAffordanceConfig noteTaskQuickAffordanceConfig7 = this.this$0;
            if (noteTaskQuickAffordanceConfig7.isEnabled && z && z4 && z7) {
                LockscreenNoteTakingAvailability lockscreenNoteTakingAvailability = noteTaskQuickAffordanceConfig7.lockscreenNoteTakingAvailability;
                this.Z$0 = z;
                this.Z$1 = z2;
                this.Z$2 = z3;
                this.Z$3 = z4;
                this.Z$4 = z6;
                this.Z$5 = z7;
                this.label = 1;
                obj = lockscreenNoteTakingAvailability.isLockscreenNoteTakingEnabled(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE;
        }
        if (i != 1) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (((Boolean) obj).booleanValue()) {
            NoteTaskQuickAffordanceConfig noteTaskQuickAffordanceConfig8 = this.this$0;
            noteTaskQuickAffordanceConfig8.getClass();
            return new KeyguardQuickAffordanceConfig.LockScreenState.Visible(new Icon.Resource(noteTaskQuickAffordanceConfig8.getPickerIconResourceId(), new ContentDescription.Resource(R.string.note_task_button_label)));
        }
        return KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE;
    }
}
