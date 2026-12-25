package com.heytap.accessory;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.heytap.accessory.BaseJobAgent;
import com.heytap.accessory.bean.PeerAgent;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.logging.SdkLog;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@TargetApi(21)
/* loaded from: classes6.dex */
public class BaseJobService extends JobService implements IJobListener {
    private static final AtomicInteger CURRENT_JOB_ID = new AtomicInteger(0);
    private static final int MAXIMUM_JOB_DELAY = 3000;
    private static final int REQUEST_TYPE_CONNECTION = 1;
    private static final int REQUEST_TYPE_MESSAGE = 2;
    private static final String TAG = "[SDK.BaseJobService]";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class a implements BaseJobAgent.RequestAgentCallback {
        public final int a;
        public final JobParameters b;
        public final BaseJobService c;

        public a(int i, JobParameters jobParameters, BaseJobService baseJobService) {
            this.a = i;
            this.b = jobParameters;
            this.c = baseJobService;
        }

        @Override // com.heytap.accessory.BaseJobAgent.RequestAgentCallback
        public final void onAgentAvailable(BaseJobAgent baseJobAgent) {
            SdkLog.d(BaseJobService.TAG, "onAgentAvailable");
            this.c.onAgentCreated(this.a, baseJobAgent, this.b);
        }

        @Override // com.heytap.accessory.BaseJobAgent.RequestAgentCallback
        public final void onError(int i, String str) {
            StringBuilder sb = new StringBuilder("Request failed. Type = ");
            RectList$$ExternalSyntheticOutline0.m(this.a, i, ". ErrorCode : ", ". ErrorMsg: ", sb);
            sb.append(str);
            SdkLog.e(BaseJobService.TAG, sb.toString());
        }
    }

    private void handleConnectionRequest(JobParameters jobParameters) {
        SdkLog.d(TAG, "handleConnectionRequest ");
        requestAgent(jobParameters.getExtras().getString(AFConstants.EXTRA_AGENT_IMPL_CLASS), new a(1, jobParameters, this));
    }

    private void handleMessageReceived(JobParameters jobParameters) {
        SdkLog.d(TAG, "handleMessageReceived ");
        requestAgent(jobParameters.getExtras().getString(AFConstants.EXTRA_AGENT_IMPL_CLASS), new a(2, jobParameters, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAgentCreated(int i, BaseJobAgent baseJobAgent, JobParameters jobParameters) {
        if (i == 1) {
            baseJobAgent.handleConnectionRequest(jobParameters, this);
        }
    }

    private void requestAgent(String str, a aVar) {
        BaseJobAgent.requestAgent(getApplicationContext(), str, aVar);
    }

    private static void scheduleJob(Context context, String str, String str2, long j, String str3, PeerAgent peerAgent) {
        SdkLog.d(TAG, "scheduleJob for class: " + str2);
        JobInfo.Builder builder = new JobInfo.Builder(CURRENT_JOB_ID.getAndIncrement(), new ComponentName(context, (Class<?>) BaseJobService.class));
        builder.setPriority(500);
        builder.setExpedited(true);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("action", str);
        persistableBundle.putString(AFConstants.EXTRA_AGENT_IMPL_CLASS, str2);
        persistableBundle.putLong("transactionId", j);
        persistableBundle.putString(AFConstants.EXTRA_AGENT_ID, str3);
        if (peerAgent == null) {
            persistableBundle.putStringArray("peerAgent", null);
        } else {
            List<String> content = peerAgent.getContent();
            persistableBundle.putStringArray("peerAgent", (String[]) content.toArray(new String[content.size()]));
        }
        builder.setExtras(persistableBundle);
        ((JobScheduler) context.getSystemService("jobscheduler")).schedule(builder.build());
        SdkLog.d(TAG, "Schedule a job has been executed");
    }

    public static void scheduleMessageJob(Context context, String str, long j, String str2, PeerAgent peerAgent) {
        SdkLog.d(TAG, "Schedule Message indication Job for class: " + str);
        scheduleJob(context, BaseMessage.ACTION_ACCESSORY_MESSAGE_RECEIVED, str, j, str2, peerAgent);
    }

    public static void scheduleSCJob(Context context, String str, long j, String str2, PeerAgent peerAgent) {
        SdkLog.d(TAG, "Schedule SC indication Job for class: " + str);
        scheduleJob(context, "com.heytap.accessory.action.SERVICE_CONNECTION_REQUESTED", str, j, str2, peerAgent);
    }

    @Override // android.app.Service
    public void onCreate() {
        SdkLog.d(TAG, "onCreate ");
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        SdkLog.d(TAG, "onDestroy ");
        super.onDestroy();
    }

    @Override // com.heytap.accessory.IJobListener
    public void onJobFinished(JobParameters jobParameters) {
        SdkLog.d(TAG, "onJobFinished ");
        jobFinished(jobParameters, false);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("action");
        SdkLog.d(TAG, "onStartJob, action = " + string);
        if (string == null) {
            return true;
        }
        if ("com.heytap.accessory.action.SERVICE_CONNECTION_REQUESTED".equalsIgnoreCase(string)) {
            SdkLog.d(TAG, "Received incoming connection indication");
            handleConnectionRequest(jobParameters);
            return true;
        }
        if (!BaseMessage.ACTION_ACCESSORY_MESSAGE_RECEIVED.equalsIgnoreCase(string)) {
            return true;
        }
        SdkLog.d(TAG, "Received message received indication");
        handleMessageReceived(jobParameters);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        SdkLog.d(TAG, "onStopJob ");
        return true;
    }
}
