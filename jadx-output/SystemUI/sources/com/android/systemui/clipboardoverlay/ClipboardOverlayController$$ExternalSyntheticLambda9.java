package com.android.systemui.clipboardoverlay;

import android.app.RemoteAction;
import android.view.textclassifier.TextLinks;
import com.android.systemui.screenshot.OverlayActionChip;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Optional;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ClipboardOverlayController$$ExternalSyntheticLambda9 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ClipboardOverlayController f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ ClipboardOverlayController$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ClipboardOverlayController clipboardOverlayController = this.f$0;
                ClipboardModel clipboardModel = (ClipboardModel) this.f$1;
                ClipboardOverlayUtils clipboardOverlayUtils = clipboardOverlayController.mClipboardUtils;
                TextLinks textLinks = clipboardModel.getTextLinks();
                String source = clipboardModel.getSource();
                clipboardOverlayUtils.getClass();
                ArrayList arrayList = new ArrayList();
                for (TextLinks.TextLink textLink : textLinks.getLinks()) {
                    if (textLink.getEnd() - textLink.getStart() >= textLinks.getText().length() * 0.8f) {
                        arrayList.addAll(clipboardOverlayUtils.mTextClassifier.classifyText(textLinks.getText(), textLink.getStart(), textLink.getEnd(), null).getActions());
                    }
                }
                Stream stream = arrayList.stream();
                ClipboardOverlayUtils$$ExternalSyntheticLambda0 clipboardOverlayUtils$$ExternalSyntheticLambda0 = new ClipboardOverlayUtils$$ExternalSyntheticLambda0();
                clipboardOverlayUtils$$ExternalSyntheticLambda0.f$0 = source;
                VarHandle.storeStoreFence();
                Optional optionalFindFirst = stream.filter(clipboardOverlayUtils$$ExternalSyntheticLambda0).findFirst();
                if (clipboardModel.equals(clipboardOverlayController.mClipboardModel)) {
                    ClipboardOverlayController$$ExternalSyntheticLambda5 clipboardOverlayController$$ExternalSyntheticLambda5 = new ClipboardOverlayController$$ExternalSyntheticLambda5(1);
                    clipboardOverlayController$$ExternalSyntheticLambda5.f$0 = clipboardOverlayController;
                    VarHandle.storeStoreFence();
                    optionalFindFirst.ifPresent(clipboardOverlayController$$ExternalSyntheticLambda5);
                    break;
                }
                break;
            default:
                ClipboardOverlayController clipboardOverlayController2 = this.f$0;
                RemoteAction remoteAction = (RemoteAction) this.f$1;
                ClipboardOverlayView clipboardOverlayView = clipboardOverlayController2.mView;
                ClipboardOverlayController$$ExternalSyntheticLambda1 clipboardOverlayController$$ExternalSyntheticLambda1 = new ClipboardOverlayController$$ExternalSyntheticLambda1(2);
                clipboardOverlayController$$ExternalSyntheticLambda1.f$0 = clipboardOverlayController2;
                VarHandle.storeStoreFence();
                clipboardOverlayView.getClass();
                OverlayActionChip overlayActionChipCreateActionChip = ClipboardOverlayUtils.getClipboardOverlayControllerEx().createActionChip(clipboardOverlayView.mActionContainer, remoteAction, clipboardOverlayController$$ExternalSyntheticLambda1);
                clipboardOverlayView.mActionContainer.addView(overlayActionChipCreateActionChip);
                clipboardOverlayView.mActionChips.add(overlayActionChipCreateActionChip);
                break;
        }
    }
}
