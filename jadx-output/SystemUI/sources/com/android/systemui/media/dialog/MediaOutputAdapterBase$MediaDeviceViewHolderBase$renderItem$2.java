package com.android.systemui.media.dialog;

import android.view.View;
import com.android.systemui.media.dialog.MediaOutputAdapterBase;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaOutputAdapterBase$MediaDeviceViewHolderBase$renderItem$2 implements View.OnClickListener {
    public /* synthetic */ MediaOutputAdapterBase.MediaDeviceViewHolderBase this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MediaOutputAdapterBase mediaOutputAdapterBase = MediaOutputAdapterBase.this;
        mediaOutputAdapterBase.getMController().cancelMuteAwaitConnection();
        mediaOutputAdapterBase.notifyDataSetChanged();
    }
}
