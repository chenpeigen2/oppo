package com.android.wm.shell.pip.phone;

import android.os.Binder;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.view.BatchedInputEventReceiver;
import android.view.Choreographer;
import android.view.IWindowManager;
import android.view.InputChannel;
import android.view.InputEvent;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.runtime.composer.gapbuffer.changelist.ChangeList$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class PipInputConsumer {
    private static final String TAG = "PipInputConsumer";
    private InputEventReceiver mInputEventReceiver;
    private InputListener mListener;
    private final ShellExecutor mMainExecutor;
    private final String mName;
    private RegistrationListener mRegistrationListener;
    private final IBinder mToken = new Binder();
    private final IWindowManager mWindowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class InputEventReceiver extends BatchedInputEventReceiver {
        public InputEventReceiver(InputChannel inputChannel, Looper looper, Choreographer choreographer) {
            super(inputChannel, looper, choreographer);
        }

        public void onInputEvent(InputEvent inputEvent) {
            try {
                boolean zOnInputEvent = PipInputConsumer.this.mListener != null ? PipInputConsumer.this.mListener.onInputEvent(inputEvent) : true;
            } finally {
                finishInputEvent(inputEvent, true);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface InputListener {
        boolean onInputEvent(InputEvent inputEvent);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface RegistrationListener {
        void onRegistrationChanged(boolean z);
    }

    public PipInputConsumer(IWindowManager iWindowManager, String str, ShellExecutor shellExecutor) {
        this.mWindowManager = iWindowManager;
        this.mName = str;
        this.mMainExecutor = shellExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerInputConsumer$1(InputChannel inputChannel) {
        this.mInputEventReceiver = new InputEventReceiver(inputChannel, Looper.myLooper(), Choreographer.getInstance());
        RegistrationListener registrationListener = this.mRegistrationListener;
        if (registrationListener != null) {
            registrationListener.onRegistrationChanged(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setRegistrationListener$0() {
        RegistrationListener registrationListener = this.mRegistrationListener;
        if (registrationListener != null) {
            registrationListener.onRegistrationChanged(this.mInputEventReceiver != null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$unregisterInputConsumer$2() {
        RegistrationListener registrationListener = this.mRegistrationListener;
        if (registrationListener != null) {
            registrationListener.onRegistrationChanged(false);
        }
    }

    public void dump(PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m(str);
        sbM.append(TAG);
        printWriter.println(sbM.toString());
        StringBuilder sb = new StringBuilder();
        sb.append(strM);
        sb.append("registered=");
        OplusLockIconView$$ExternalSyntheticOutline0.m(sb, this.mInputEventReceiver != null, printWriter);
    }

    public boolean isRegistered() {
        return this.mInputEventReceiver != null;
    }

    public void registerInputConsumer() {
        if (this.mInputEventReceiver != null) {
            return;
        }
        try {
            this.mWindowManager.destroyInputConsumer(this.mToken, 0);
            InputChannel inputChannelCreateInputConsumer = this.mWindowManager.createInputConsumer(this.mToken, this.mName, 0);
            ShellExecutor shellExecutor = this.mMainExecutor;
            PipInputConsumer$$ExternalSyntheticLambda0 pipInputConsumer$$ExternalSyntheticLambda0 = new PipInputConsumer$$ExternalSyntheticLambda0();
            pipInputConsumer$$ExternalSyntheticLambda0.f$0 = this;
            pipInputConsumer$$ExternalSyntheticLambda0.f$1 = inputChannelCreateInputConsumer;
            VarHandle.storeStoreFence();
            shellExecutor.execute(pipInputConsumer$$ExternalSyntheticLambda0);
        } catch (RemoteException e) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
                ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -678909581970427432L, 0L, String.valueOf(TAG), String.valueOf(e));
            }
            throw e.rethrowFromSystemServer();
        }
    }

    public void setInputListener(InputListener inputListener) {
        this.mListener = inputListener;
    }

    public void setRegistrationListener(RegistrationListener registrationListener) {
        this.mRegistrationListener = registrationListener;
        ShellExecutor shellExecutor = this.mMainExecutor;
        PipInputConsumer$$ExternalSyntheticLambda1 pipInputConsumer$$ExternalSyntheticLambda1 = new PipInputConsumer$$ExternalSyntheticLambda1(1);
        pipInputConsumer$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        shellExecutor.execute(pipInputConsumer$$ExternalSyntheticLambda1);
    }

    public void unregisterInputConsumer() {
        if (this.mInputEventReceiver == null) {
            return;
        }
        int i = 0;
        try {
            this.mWindowManager.destroyInputConsumer(this.mToken, 0);
        } catch (RemoteException e) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
                ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -2654699908319398243L, 0L, String.valueOf(TAG), String.valueOf(e));
            }
        }
        this.mInputEventReceiver.dispose();
        this.mInputEventReceiver = null;
        ShellExecutor shellExecutor = this.mMainExecutor;
        PipInputConsumer$$ExternalSyntheticLambda1 pipInputConsumer$$ExternalSyntheticLambda1 = new PipInputConsumer$$ExternalSyntheticLambda1(i);
        pipInputConsumer$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        shellExecutor.execute(pipInputConsumer$$ExternalSyntheticLambda1);
    }
}
