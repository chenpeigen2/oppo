package com.android.systemui.statusbar.policy;

import android.util.Pair;
import android.view.ContentInfo;
import android.view.OnReceiveContentListener;
import android.view.View;
import com.android.systemui.statusbar.policy.RemoteInputView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class RemoteInputView$RemoteEditText$$ExternalSyntheticLambda0 implements OnReceiveContentListener {
    public /* synthetic */ RemoteInputView.RemoteEditText f$0;

    @Override // android.view.OnReceiveContentListener
    public final ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
        RemoteInputView.RemoteEditText remoteEditText = this.f$0;
        int i = RemoteInputView.RemoteEditText.$r8$clinit;
        Pair pairPartition = contentInfo.partition(new RemoteInputView$RemoteEditText$$ExternalSyntheticLambda2());
        ContentInfo contentInfo2 = (ContentInfo) pairPartition.first;
        ContentInfo contentInfo3 = (ContentInfo) pairPartition.second;
        if (contentInfo2 != null) {
            remoteEditText.mRemoteInputView.setAttachment(contentInfo2);
        }
        return contentInfo3;
    }
}
