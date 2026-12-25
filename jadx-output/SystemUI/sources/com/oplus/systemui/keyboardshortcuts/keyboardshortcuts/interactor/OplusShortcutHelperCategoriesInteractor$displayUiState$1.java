package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.interactor;

import android.content.res.Resources;
import android.view.InputDevice;
import android.view.KeyboardShortcutGroup;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.data.OplusShortcutState;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.helper.OplusDeviceLayoutConfig;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.interactor.OplusShortcutsUiState;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class OplusShortcutHelperCategoriesInteractor$displayUiState$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;
    final /* synthetic */ OplusShortcutHelperCategoriesInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusShortcutHelperCategoriesInteractor$displayUiState$1(OplusShortcutHelperCategoriesInteractor oplusShortcutHelperCategoriesInteractor, Continuation continuation) {
        super(4, continuation);
        this.this$0 = oplusShortcutHelperCategoriesInteractor;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        OplusShortcutHelperCategoriesInteractor$displayUiState$1 oplusShortcutHelperCategoriesInteractor$displayUiState$1 = new OplusShortcutHelperCategoriesInteractor$displayUiState$1(this.this$0, (Continuation) obj4);
        oplusShortcutHelperCategoriesInteractor$displayUiState$1.L$0 = (List) obj;
        oplusShortcutHelperCategoriesInteractor$displayUiState$1.L$1 = (OplusShortcutState) obj2;
        oplusShortcutHelperCategoriesInteractor$displayUiState$1.L$2 = (InputDevice) obj3;
        return oplusShortcutHelperCategoriesInteractor$displayUiState$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        List<KeyboardShortcutGroup> list = (List) this.L$0;
        OplusShortcutState oplusShortcutState = (OplusShortcutState) this.L$1;
        InputDevice inputDevice = (InputDevice) this.L$2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (!(oplusShortcutState instanceof OplusShortcutState.Active) || list.isEmpty() || inputDevice == null) {
            return OplusShortcutsUiState.Inactive.INSTANCE;
        }
        int id = inputDevice.getId();
        List<OplusShortcutListItem> list2 = this.this$0.listMapper.toList(this.this$0.context, list, this.this$0.shortcutKeventSymbolBuilder.build(this.this$0.context, id));
        OplusDeviceLayoutConfig deviceLayoutConfig = this.this$0.keyboardShortcutsHelper.getDeviceLayoutConfig();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
            KeyguardService$$ExternalSyntheticOutline0.m(list2.size(), "displayUiState Active, shortcutList size=", "OplusShortcutHelperCategoriesInteractor-->", "SystemUi--KeyBoard");
        }
        return new OplusShortcutsUiState.Active(list2, deviceLayoutConfig, id);
    }
}
