package com.android.systemui.recordissue;

import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.Switch;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RecordIssueDialogDelegate$onCreate$1$2$1 implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RecordIssueDialogDelegate this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.recordissue.RecordIssueDialogDelegate$onCreate$1$2$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    RecordIssueDialogDelegate.access$onScreenRecordSwitchClicked((RecordIssueDialogDelegate) this.this$0);
                    break;
                case 1:
                    ((RecordIssueDialogDelegate) this.this$0).screenCaptureDisabledDialogDelegate.createDialog().show();
                    Switch r3 = ((RecordIssueDialogDelegate) this.this$0).screenRecordSwitch;
                    if (r3 == null) {
                        r3 = null;
                    }
                    r3.setChecked(false);
                    break;
                case 2:
                    SystemUIDialog systemUIDialogCreateDialog = new ScreenCapturePermissionDialogDelegate(((RecordIssueDialogDelegate) this.this$0).factory, ((RecordIssueDialogDelegate) this.this$0).state).createDialog();
                    RecordIssueDialogDelegate recordIssueDialogDelegate = (RecordIssueDialogDelegate) this.this$0;
                    RecordIssueDialogDelegate$onScreenRecordSwitchClicked$2$1$1 recordIssueDialogDelegate$onScreenRecordSwitchClicked$2$1$1 = new RecordIssueDialogDelegate$onScreenRecordSwitchClicked$2$1$1();
                    recordIssueDialogDelegate$onScreenRecordSwitchClicked$2$1$1.this$0 = recordIssueDialogDelegate;
                    VarHandle.storeStoreFence();
                    systemUIDialogCreateDialog.setOnCancelListener(recordIssueDialogDelegate$onScreenRecordSwitchClicked$2$1$1);
                    systemUIDialogCreateDialog.show();
                    break;
                default:
                    ((Button) this.this$0).setEnabled(true);
                    break;
            }
        }
    }

    public /* synthetic */ RecordIssueDialogDelegate$onCreate$1$2$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.state.setRecordScreen(z);
                if (z) {
                    Executor executor = this.this$0.bgExecutor;
                    RecordIssueDialogDelegate recordIssueDialogDelegate = this.this$0;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                    anonymousClass1.this$0 = recordIssueDialogDelegate;
                    VarHandle.storeStoreFence();
                    executor.execute(anonymousClass1);
                    break;
                }
                break;
            default:
                this.this$0.state.setTakeBugreport(z);
                break;
        }
    }
}
