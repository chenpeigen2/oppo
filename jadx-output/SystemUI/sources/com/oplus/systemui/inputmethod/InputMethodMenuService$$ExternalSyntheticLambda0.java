package com.oplus.systemui.inputmethod;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class InputMethodMenuService$$ExternalSyntheticLambda0 implements DialogInterface.OnClickListener {
    public /* synthetic */ InputMethodMenuService f$0;
    public /* synthetic */ Intent f$1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        InputMethodMenuService inputMethodMenuService = this.f$0;
        Intent intent = this.f$1;
        Uri uri = InputMethodMenuService.URI_FOLDING_MODE;
        try {
            inputMethodMenuService.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            inputMethodMenuService.debugLog("startActivity " + e.getMessage());
        }
    }
}
