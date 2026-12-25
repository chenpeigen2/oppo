package com.android.systemui.statusbar.policy;

import android.text.SpannedString;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class RemoteInputView$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ RemoteInputView f$0;

    @Override // java.lang.Runnable
    public final void run() {
        RemoteInputView remoteInputView = this.f$0;
        remoteInputView.mRemoteInputEntryAdapter.setRemoteInputTextWhenReset(SpannedString.valueOf(remoteInputView.mEditText.getText()));
        remoteInputView.mEditText.getText().clear();
        remoteInputView.mEditText.setText("");
        remoteInputView.mEditText.setEnabled(remoteInputView.isAggregatedVisible());
        remoteInputView.mSendButton.setVisibility(0);
        remoteInputView.updateSendButton();
        remoteInputView.setAttachment(null);
        remoteInputView.mResetting = false;
    }
}
