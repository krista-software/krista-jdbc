2025-08-07T14:27:38.284935Z | 2025-08-07 14:27:38 DEBUG JerseyHttpHandler:46 - Received on 7ad2bbfc: DefaultHttpRequest
2025-08-07T14:27:38.286452Z | 2025-08-07 14:27:38 DEBUG JerseyHttpHandler:48 - Got HttpRequest on 7ad2bbfc
2025-08-07T14:27:38.287657Z | 2025-08-07 14:27:38 DEBUG ChannelTracker:85 - localhost:42675: Channel got active: 7ad2bbfc
2025-08-07T14:27:38.289081Z | 2025-08-07 14:27:38 DEBUG MaxConnectionHandler:94 - Moving connection from idle to busy: 7ad2bbfc
2025-08-07T14:27:38.291410Z | 2025-08-07 14:27:38 DEBUG JerseyHttpHandler:46 - Received on 7ad2bbfc:
2025-08-07T14:27:38.292576Z | 2025-08-07 14:27:38 DEBUG JerseyHttpHandler:76 - Got HttpContent on 7ad2bbfc
2025-08-07T14:27:38.293822Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:248 - StreamID: aedac08b-1e4c-4ebd-86bd-e4faea6bfbdb - Content #1 Received: EmptyLastHttpContent
2025-08-07T14:27:38.295846Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:262 - StreamID: aedac08b-1e4c-4ebd-86bd-e4faea6bfbdb - Last content received
2025-08-07T14:27:38.297700Z | 2025-08-07 14:27:38 DEBUG JerseyHttpHandler:92 - Got LastHttpContent on 7ad2bbfc
2025-08-07T14:27:38.349169Z | 2025-08-07 14:27:38 DEBUG ChannelTracker:115 - localhost:42675: Channel got inactive: 7ad2bbfc
2025-08-07T14:27:38.350607Z | 2025-08-07 14:27:38 DEBUG ServerRequestTracker:203 - SUCCESS: localhost:42675 [6] GET http://localhost:42675/ws_55e9de3e-610c-4bdd-b840-0e8307926ad7/invoker/INV_888b0f7b-85d7-41c5-bb04-42a82c60f615/extension/catalog/requests: 200 (0.059s)
2025-08-07T14:27:38.353195Z | 2025-08-07 14:27:38 DEBUG ContainerRequestProcessor:95 - StreamID: aedac08b-1e4c-4ebd-86bd-e4faea6bfbdb - Closing ChunkedInputStream for channel: 7ad2bbfc, Thread: netty://localhost:42675/worker-1, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@11b99fbe
2025-08-07T14:27:38.356188Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:297 - StreamID: aedac08b-1e4c-4ebd-86bd-e4faea6bfbdb - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.JerseyHttpHandler.removeProcessor(JerseyHttpHandler.java:122) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:305) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <-
2025-08-07T14:27:38.365349Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:298 - StreamID: aedac08b-1e4c-4ebd-86bd-e4faea6bfbdb - Thread netty://localhost:42675/worker-1 starting close at 1754576858365
2025-08-07T14:27:38.367398Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:303 - StreamID: aedac08b-1e4c-4ebd-86bd-e4faea6bfbdb - Closing stream as end reached
2025-08-07T14:27:38.369050Z | 2025-08-07 14:27:38 DEBUG MaxConnectionHandler:102 - Moving connection from busy to idle: 7ad2bbfc
2025-08-07T14:27:38.370562Z | 2025-08-07 14:27:38 DEBUG ContainerRequestProcessor:318 - Calling closeChunkedInputStream() from writeLast finally block for channel: 7ad2bbfc
2025-08-07T14:27:38.372160Z | 2025-08-07 14:27:38 DEBUG ContainerRequestProcessor:95 - StreamID: aedac08b-1e4c-4ebd-86bd-e4faea6bfbdb - Closing ChunkedInputStream for channel: 7ad2bbfc, Thread: netty://localhost:42675/worker-1, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@11b99fbe
2025-08-07T14:27:38.374768Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:297 - StreamID: aedac08b-1e4c-4ebd-86bd-e4faea6bfbdb - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:320) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <- io.netty.channel.nio.NioEventLoop.run(NioEventLoop.java:569) <-
2025-08-07T14:27:38.383203Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:298 - StreamID: aedac08b-1e4c-4ebd-86bd-e4faea6bfbdb - Thread netty://localhost:42675/worker-1 starting close at 1754576858383
2025-08-07T14:27:38.384890Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:303 - StreamID: aedac08b-1e4c-4ebd-86bd-e4faea6bfbdb - Closing stream as end reached
2025-08-07T14:27:38.387233Z | 2025-08-07 14:27:38 DEBUG JerseyHttpHandler:46 - Received on 7ad2bbfc: DefaultHttpRequest
2025-08-07T14:27:38.388178Z | 2025-08-07 14:27:38 DEBUG JerseyHttpHandler:48 - Got HttpRequest on 7ad2bbfc
2025-08-07T14:27:38.389011Z | 2025-08-07 14:27:38 DEBUG ChannelTracker:85 - localhost:42675: Channel got active: 7ad2bbfc
2025-08-07T14:27:38.389972Z | 2025-08-07 14:27:38 DEBUG MaxConnectionHandler:94 - Moving connection from idle to busy: 7ad2bbfc
2025-08-07T14:27:38.394554Z | 2025-08-07 14:27:38 DEBUG JerseyHttpHandler:46 - Received on 7ad2bbfc: DefaultHttpContent
2025-08-07T14:27:38.396018Z | 2025-08-07 14:27:38 DEBUG JerseyHttpHandler:76 - Got HttpContent on 7ad2bbfc
2025-08-07T14:27:38.397375Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:248 - StreamID: 834c1abf-7fe8-45e7-90fc-d6fc1f2fa1fb - Content #1 Received: DefaultHttpContent(data: PooledSlicedByteBuf(ridx: 0, widx: 1799, cap: 1799/1799, unwrapped: PooledUnsafeDirectByteBuf(ridx: 3817, widx: 3822, cap: 16384)), decoderResult: success)
2025-08-07T14:27:38.400648Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:120 - StreamID: 834c1abf-7fe8-45e7-90fc-d6fc1f2fa1fb - Thread pool-5-thread-1 starting read at 1754576858398
2025-08-07T14:27:38.402342Z | 2025-08-07 14:27:38 DEBUG JerseyHttpHandler:46 - Received on 7ad2bbfc:
2025-08-07T14:27:38.403134Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:121 - StreamID: 834c1abf-7fe8-45e7-90fc-d6fc1f2fa1fb - Thread pool-5-thread-1 starting read bytes: 8192, off: 0, len: 8192
2025-08-07T14:27:38.404765Z | 2025-08-07 14:27:38 DEBUG JerseyHttpHandler:76 - Got HttpContent on 7ad2bbfc
2025-08-07T14:27:38.406210Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:248 - StreamID: 834c1abf-7fe8-45e7-90fc-d6fc1f2fa1fb - Content #2 Received: EmptyLastHttpContent
2025-08-07T14:27:38.407700Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:262 - StreamID: 834c1abf-7fe8-45e7-90fc-d6fc1f2fa1fb - Last content received
2025-08-07T14:27:38.409037Z | 2025-08-07 14:27:38 DEBUG JerseyHttpHandler:92 - Got LastHttpContent on 7ad2bbfc
2025-08-07T14:27:38.411108Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:145 - StreamID: 834c1abf-7fe8-45e7-90fc-d6fc1f2fa1fb - End of stream reached during read, total read: 1799
2025-08-07T14:27:38.412691Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:163 - StreamID: 834c1abf-7fe8-45e7-90fc-d6fc1f2fa1fb - Thread pool-5-thread-1 finished read at 1754576858412
2025-08-07T14:27:38.415485Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:120 - StreamID: 834c1abf-7fe8-45e7-90fc-d6fc1f2fa1fb - Thread pool-5-thread-1 starting read at 1754576858415
2025-08-07T14:27:38.417211Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:121 - StreamID: 834c1abf-7fe8-45e7-90fc-d6fc1f2fa1fb - Thread pool-5-thread-1 starting read bytes: 8192, off: 0, len: 8192
2025-08-07T14:27:38.418923Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:145 - StreamID: 834c1abf-7fe8-45e7-90fc-d6fc1f2fa1fb - End of stream reached during read, total read: 0
2025-08-07T14:27:38.420422Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:163 - StreamID: 834c1abf-7fe8-45e7-90fc-d6fc1f2fa1fb - Thread pool-5-thread-1 finished read at 1754576858420
2025-08-07T14:27:38.422076Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:297 - StreamID: 834c1abf-7fe8-45e7-90fc-d6fc1f2fa1fb - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- org.glassfish.jersey.message.internal.EntityInputStream.close(EntityInputStream.java:135) <- org.glassfish.jersey.message.internal.InboundMessageContext$EntityContent.close(InboundMessageContext.java:142) <- org.glassfish.jersey.message.internal.InboundMessageContext$EntityContent.close(InboundMessageContext.java:134) <- org.glassfish.jersey.message.internal.ReaderWriter.safelyClose(ReaderWriter.java:260) <- org.glassfish.jersey.message.internal.InboundMessageContext.readEntity(InboundMessageContext.java:941) <- org.glassfish.jersey.server.ContainerRequest.readEntity(ContainerRequest.java:290) <- org.glassfish.jersey.server.internal.inject.EntityParamValueParamProvider$EntityValueSupplier.apply(EntityParamValueParamProvider.java:73) <- org.glassfish.jersey.server.internal.inject.EntityParamValueParamProvider$EntityValueSupplier.apply(EntityParamValueParamProvider.java:56) <-
2025-08-07T14:27:38.432168Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:298 - StreamID: 834c1abf-7fe8-45e7-90fc-d6fc1f2fa1fb - Thread pool-5-thread-1 starting close at 1754576858431
2025-08-07T14:27:38.433700Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:303 - StreamID: 834c1abf-7fe8-45e7-90fc-d6fc1f2fa1fb - Closing stream as end reached
2025-08-07T14:27:38.450199Z | 2025-08-07 14:27:38 INFO  LoadArea:59 - Returning test mapping data for testing purposes
2025-08-07T14:27:38.451689Z | 2025-08-07 14:27:38 INFO  LoadArea:69 - Successfully returned 43 mapping entries
2025-08-07T14:27:38.468283Z | 2025-08-07 14:27:38 DEBUG ChannelTracker:115 - localhost:42675: Channel got inactive: 7ad2bbfc
2025-08-07T14:27:38.469637Z | 2025-08-07 14:27:38 DEBUG ServerRequestTracker:203 - SUCCESS: localhost:42675 [7] POST http://localhost:42675/ws_55e9de3e-610c-4bdd-b840-0e8307926ad7/invoker/INV_888b0f7b-85d7-41c5-bb04-42a82c60f615/request/extensionResponse/catalog/localDomainRequest_89bc01b5-efb8-4f79-94a1-38f2d9fccc34: 200 (0.078s)
2025-08-07T14:27:38.472571Z | 2025-08-07 14:27:38 DEBUG ContainerRequestProcessor:95 - StreamID: 834c1abf-7fe8-45e7-90fc-d6fc1f2fa1fb - Closing ChunkedInputStream for channel: 7ad2bbfc, Thread: netty://localhost:42675/worker-1, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@1e94256b
2025-08-07T14:27:38.475199Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:297 - StreamID: 834c1abf-7fe8-45e7-90fc-d6fc1f2fa1fb - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.JerseyHttpHandler.removeProcessor(JerseyHttpHandler.java:122) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:305) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <-
2025-08-07T14:27:38.484007Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:298 - StreamID: 834c1abf-7fe8-45e7-90fc-d6fc1f2fa1fb - Thread netty://localhost:42675/worker-1 starting close at 1754576858483
2025-08-07T14:27:38.485827Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:303 - StreamID: 834c1abf-7fe8-45e7-90fc-d6fc1f2fa1fb - Closing stream as end reached
2025-08-07T14:27:38.487196Z | 2025-08-07 14:27:38 DEBUG MaxConnectionHandler:102 - Moving connection from busy to idle: 7ad2bbfc
2025-08-07T14:27:38.488264Z | 2025-08-07 14:27:38 DEBUG ContainerRequestProcessor:318 - Calling closeChunkedInputStream() from writeLast finally block for channel: 7ad2bbfc
2025-08-07T14:27:38.489731Z | 2025-08-07 14:27:38 DEBUG ContainerRequestProcessor:95 - StreamID: 834c1abf-7fe8-45e7-90fc-d6fc1f2fa1fb - Closing ChunkedInputStream for channel: 7ad2bbfc, Thread: netty://localhost:42675/worker-1, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@1e94256b
2025-08-07T14:27:38.492384Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:297 - StreamID: 834c1abf-7fe8-45e7-90fc-d6fc1f2fa1fb - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:320) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <- io.netty.channel.nio.NioEventLoop.run(NioEventLoop.java:569) <-
2025-08-07T14:27:38.501654Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:298 - StreamID: 834c1abf-7fe8-45e7-90fc-d6fc1f2fa1fb - Thread netty://localhost:42675/worker-1 starting close at 1754576858501
2025-08-07T14:27:38.503341Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:303 - StreamID: 834c1abf-7fe8-45e7-90fc-d6fc1f2fa1fb - Closing stream as end reached
2025-08-07T14:27:38.707683Z | 2025-08-07 14:27:38 DEBUG JerseyHttpHandler:46 - Received on 7ad2bbfc: DefaultHttpRequest
2025-08-07T14:27:38.708663Z | 2025-08-07 14:27:38 DEBUG JerseyHttpHandler:48 - Got HttpRequest on 7ad2bbfc
2025-08-07T14:27:38.709507Z | 2025-08-07 14:27:38 DEBUG ChannelTracker:85 - localhost:42675: Channel got active: 7ad2bbfc
2025-08-07T14:27:38.710476Z | 2025-08-07 14:27:38 DEBUG MaxConnectionHandler:94 - Moving connection from idle to busy: 7ad2bbfc
2025-08-07T14:27:38.712317Z | 2025-08-07 14:27:38 DEBUG JerseyHttpHandler:46 - Received on 7ad2bbfc: DefaultHttpContent
2025-08-07T14:27:38.713641Z | 2025-08-07 14:27:38 DEBUG JerseyHttpHandler:76 - Got HttpContent on 7ad2bbfc
2025-08-07T14:27:38.714672Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:120 - StreamID: 15fb0e54-a985-4c09-816a-2bfdfd86c556 - Thread pool-5-thread-1 starting read at 1754576858714
2025-08-07T14:27:38.716230Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:248 - StreamID: 15fb0e54-a985-4c09-816a-2bfdfd86c556 - Content #1 Received: DefaultHttpContent(data: PooledSlicedByteBuf(ridx: 0, widx: 6175, cap: 6175/6175, unwrapped: PooledUnsafeDirectByteBuf(ridx: 8192, widx: 8192, cap: 8192)), decoderResult: success)
2025-08-07T14:27:38.719059Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:121 - StreamID: 15fb0e54-a985-4c09-816a-2bfdfd86c556 - Thread pool-5-thread-1 starting read bytes: 8192, off: 0, len: 8192
2025-08-07T14:27:38.720750Z | 2025-08-07 14:27:38 DEBUG JerseyHttpHandler:46 - Received on 7ad2bbfc: DefaultHttpContent
2025-08-07T14:27:38.722131Z | 2025-08-07 14:27:38 DEBUG JerseyHttpHandler:76 - Got HttpContent on 7ad2bbfc
2025-08-07T14:27:38.723012Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:248 - StreamID: 15fb0e54-a985-4c09-816a-2bfdfd86c556 - Content #2 Received: DefaultHttpContent(data: PooledSlicedByteBuf(ridx: 0, widx: 2017, cap: 2017/2017, unwrapped: PooledUnsafeDirectByteBuf(ridx: 2019, widx: 4301, cap: 65536)), decoderResult: success)
2025-08-07T14:27:38.726271Z | 2025-08-07 14:27:38 DEBUG JerseyHttpHandler:46 - Received on 7ad2bbfc: DefaultHttpContent
2025-08-07T14:27:38.727165Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:153 - StreamID: 15fb0e54-a985-4c09-816a-2bfdfd86c556 - Bytes read: 8192, Last byte: 105
2025-08-07T14:27:38.728448Z | 2025-08-07 14:27:38 DEBUG JerseyHttpHandler:76 - Got HttpContent on 7ad2bbfc
2025-08-07T14:27:38.729272Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:163 - StreamID: 15fb0e54-a985-4c09-816a-2bfdfd86c556 - Thread pool-5-thread-1 finished read at 1754576858728
2025-08-07T14:27:38.730766Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:248 - StreamID: 15fb0e54-a985-4c09-816a-2bfdfd86c556 - Content #3 Received: DefaultHttpContent(data: PooledSlicedByteBuf(ridx: 0, widx: 2270, cap: 2270/2270, unwrapped: PooledUnsafeDirectByteBuf(ridx: 4296, widx: 4301, cap: 65536)), decoderResult: success)
2025-08-07T14:27:38.733740Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:120 - StreamID: 15fb0e54-a985-4c09-816a-2bfdfd86c556 - Thread pool-5-thread-1 starting read at 1754576858731
2025-08-07T14:27:38.735336Z | 2025-08-07 14:27:38 DEBUG JerseyHttpHandler:46 - Received on 7ad2bbfc:
2025-08-07T14:27:38.736125Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:121 - StreamID: 15fb0e54-a985-4c09-816a-2bfdfd86c556 - Thread pool-5-thread-1 starting read bytes: 8192, off: 0, len: 8192
2025-08-07T14:27:38.737762Z | 2025-08-07 14:27:38 DEBUG JerseyHttpHandler:76 - Got HttpContent on 7ad2bbfc
2025-08-07T14:27:38.738625Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:248 - StreamID: 15fb0e54-a985-4c09-816a-2bfdfd86c556 - Content #4 Received: EmptyLastHttpContent
2025-08-07T14:27:38.740138Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:262 - StreamID: 15fb0e54-a985-4c09-816a-2bfdfd86c556 - Last content received
2025-08-07T14:27:38.741520Z | 2025-08-07 14:27:38 DEBUG JerseyHttpHandler:92 - Got LastHttpContent on 7ad2bbfc
2025-08-07T14:27:38.742398Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:145 - StreamID: 15fb0e54-a985-4c09-816a-2bfdfd86c556 - End of stream reached during read, total read: 2270
2025-08-07T14:27:38.744033Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:163 - StreamID: 15fb0e54-a985-4c09-816a-2bfdfd86c556 - Thread pool-5-thread-1 finished read at 1754576858743
2025-08-07T14:27:38.745943Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:120 - StreamID: 15fb0e54-a985-4c09-816a-2bfdfd86c556 - Thread pool-5-thread-1 starting read at 1754576858745
2025-08-07T14:27:38.747536Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:121 - StreamID: 15fb0e54-a985-4c09-816a-2bfdfd86c556 - Thread pool-5-thread-1 starting read bytes: 8192, off: 0, len: 8192
2025-08-07T14:27:38.749535Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:145 - StreamID: 15fb0e54-a985-4c09-816a-2bfdfd86c556 - End of stream reached during read, total read: 0
2025-08-07T14:27:38.751104Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:163 - StreamID: 15fb0e54-a985-4c09-816a-2bfdfd86c556 - Thread pool-5-thread-1 finished read at 1754576858750
2025-08-07T14:27:38.752694Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:297 - StreamID: 15fb0e54-a985-4c09-816a-2bfdfd86c556 - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- org.glassfish.jersey.message.internal.EntityInputStream.close(EntityInputStream.java:135) <- org.glassfish.jersey.message.internal.InboundMessageContext$EntityContent.close(InboundMessageContext.java:142) <- org.glassfish.jersey.message.internal.InboundMessageContext$EntityContent.close(InboundMessageContext.java:134) <- org.glassfish.jersey.message.internal.ReaderWriter.safelyClose(ReaderWriter.java:260) <- org.glassfish.jersey.message.internal.InboundMessageContext.readEntity(InboundMessageContext.java:941) <- org.glassfish.jersey.server.ContainerRequest.readEntity(ContainerRequest.java:290) <- org.glassfish.jersey.server.internal.inject.EntityParamValueParamProvider$EntityValueSupplier.apply(EntityParamValueParamProvider.java:73) <- org.glassfish.jersey.server.internal.inject.EntityParamValueParamProvider$EntityValueSupplier.apply(EntityParamValueParamProvider.java:56) <-
2025-08-07T14:27:38.762960Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:298 - StreamID: 15fb0e54-a985-4c09-816a-2bfdfd86c556 - Thread pool-5-thread-1 starting close at 1754576858762
2025-08-07T14:27:38.764727Z | 2025-08-07 14:27:38 DEBUG ChunkedInputStream:303 - StreamID: 15fb0e54-a985-4c09-816a-2bfdfd86c556 - Closing stream as end reached
2025-08-07T14:27:38.795213Z | 2025-08-07 14:27:38 INFO  JdbcConnectionManager:106 - Loading JDBC driver: com.microsoft.sqlserver.jdbc.SQLServerDriver
2025-08-07T14:27:38.796908Z | 2025-08-07 14:27:38 INFO  JdbcConnectionManager:139 - Processing driver file: mssql-jdbc-12.4.0.jre11.jar.zip
2025-08-07T14:27:38.798925Z | 2025-08-07 14:27:38 INFO  JdbcConnectionManager:143 - Detected ZIP file, extracting JAR: mssql-jdbc-12.4.0.jre11.jar.zip
2025-08-07T14:27:38.800457Z | 2025-08-07 14:27:38 INFO  ZipJarExtractor:29 - Extracting JAR file from ZIP: mssql-jdbc-12.4.0.jre11.jar.zip
2025-08-07T14:27:38.908328Z | 2025-08-07 14:27:38 DEBUG ZipJarExtractor:48 - Created temporary directory: /tmp/jdbc_driver_14647255647886359052
2025-08-07T14:27:38.910096Z | 2025-08-07 14:27:38 INFO  ZipJarExtractor:59 - Found JAR file in ZIP: mssql-jdbc-12.4.0.jre11.jar
2025-08-07T14:27:38.933876Z | 2025-08-07 14:27:38 INFO  ZipJarExtractor:73 - Extracted JAR file to: /tmp/jdbc_driver_14647255647886359052/mssql-jdbc-12.4.0.jre11.jar
2025-08-07T14:27:38.935543Z | 2025-08-07 14:27:38 INFO  JdbcConnectionManager:148 - Successfully extracted JAR from ZIP: Extracted from mssql-jdbc-12.4.0.jre11.jar.zip: mssql-jdbc-12.4.0.jre11.jar
2025-08-07T14:27:39.028291Z | 2025-08-07 14:27:39 INFO  JdbcConnectionManager:126 - Successfully loaded JDBC driver: com.microsoft.sqlserver.jdbc.SQLServerDriver
2025-08-07T14:27:39.029801Z | 2025-08-07 14:27:39 DEBUG JdbcAttributes:110 - Parsing connection parameters: loginTimeout="300",socketTimeout="300000",queryTimeout="300"
2025-08-07T14:27:39.031257Z | 2025-08-07 14:27:39 DEBUG JdbcAttributes:132 - Added connection parameter: loginTimeout = 300
2025-08-07T14:27:39.032217Z | 2025-08-07 14:27:39 DEBUG JdbcAttributes:132 - Added connection parameter: socketTimeout = 300000
2025-08-07T14:27:39.033242Z | 2025-08-07 14:27:39 DEBUG JdbcAttributes:132 - Added connection parameter: queryTimeout = 300
2025-08-07T14:27:39.034222Z | 2025-08-07 14:27:39 DEBUG JdbcAttributes:140 - Parsed 3 connection parameters
2025-08-07T14:27:39.035153Z | 2025-08-07 14:27:39 DEBUG JdbcConnectionManager:224 - Set connection property: queryTimeout = 300
2025-08-07T14:27:39.036234Z | 2025-08-07 14:27:39 DEBUG JdbcConnectionManager:224 - Set connection property: socketTimeout = 300000
2025-08-07T14:27:39.037284Z | 2025-08-07 14:27:39 DEBUG JdbcConnectionManager:224 - Set connection property: loginTimeout = 300
2025-08-07T14:27:39.038429Z | 2025-08-07 14:27:39 DEBUG JdbcConnectionManager:235 - Connecting to database with URL: jdbc:sqlserver://10.18.0.71:1433;databaseName=TestDB;encrypt=true;trustServerCertificate=true
2025-08-07T14:27:39.040377Z | 2025-08-07 14:27:39 DEBUG JdbcConnectionManager:236 - Connection properties: {queryTimeout=300, password=***, socketTimeout=300000, loginTimeout=300, user=SA}
2025-08-07T14:27:40.780554Z | 2025-08-07 14:27:40 INFO  DatabaseValidator:28 - Validating table 'stock_status_detail' and 43 column mappings
2025-08-07T14:27:41.135110Z | 2025-08-07 14:27:41 DEBUG DatabaseValidator:83 - Found table with name variation: stock_status_detail
2025-08-07T14:27:41.369245Z | 2025-08-07 14:27:41 DEBUG ChunkedInputStream:318 - StreamID: aedac08b-1e4c-4ebd-86bd-e4faea6bfbdb - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3078ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:27:41.386491Z | 2025-08-07 14:27:41 DEBUG ChunkedInputStream:318 - StreamID: aedac08b-1e4c-4ebd-86bd-e4faea6bfbdb - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3096ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:27:41.435223Z | 2025-08-07 14:27:41 DEBUG ChunkedInputStream:318 - StreamID: 834c1abf-7fe8-45e7-90fc-d6fc1f2fa1fb - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3044ms, ReadCount: 2, ContentCount: 2
2025-08-07T14:27:41.487498Z | 2025-08-07 14:27:41 DEBUG ChunkedInputStream:318 - StreamID: 834c1abf-7fe8-45e7-90fc-d6fc1f2fa1fb - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3096ms, ReadCount: 2, ContentCount: 2
2025-08-07T14:27:41.504887Z | 2025-08-07 14:27:41 DEBUG ChunkedInputStream:318 - StreamID: 834c1abf-7fe8-45e7-90fc-d6fc1f2fa1fb - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3113ms, ReadCount: 2, ContentCount: 2
2025-08-07T14:27:41.747524Z | 2025-08-07 14:27:41 DEBUG DatabaseValidator:116 - Found 46 columns for table 'stock_status_detail'
2025-08-07T14:27:41.749726Z | 2025-08-07 14:27:41 INFO  DatabaseValidator:55 - Table and column validation successful for table 'stock_status_detail'
2025-08-07T14:27:41.766606Z | 2025-08-07 14:27:41 DEBUG ChunkedInputStream:318 - StreamID: 15fb0e54-a985-4c09-816a-2bfdfd86c556 - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3055ms, ReadCount: 3, ContentCount: 4
2025-08-07T14:27:41.789400Z | 2025-08-07 14:27:41,788 pool-4-thread-1 DEBUG PluginManager 'Lookup' found 16 plugins
2025-08-07T14:27:41.791385Z | 2025-08-07 14:27:41,791 pool-4-thread-1 DEBUG PluginManager 'Converter' found 45 plugins
2025-08-07T14:27:41.793331Z | 2025-08-07 14:27:41,793 pool-4-thread-1 DEBUG Starting OutputStreamManager SYSTEM_OUT.false.false-2
2025-08-07T14:27:41.795490Z | 2025-08-07 14:27:41,795 pool-4-thread-1 DEBUG Starting LoggerContext[name=55054057, org.apache.logging.log4j.core.LoggerContext@6e0b2f0d]...
2025-08-07T14:27:41.797520Z | 2025-08-07 14:27:41,797 pool-4-thread-1 DEBUG Reconfiguration started for context[name=55054057] at URI null (org.apache.logging.log4j.core.LoggerContext@6e0b2f0d) with optional ClassLoader: null
2025-08-07T14:27:41.799661Z | 2025-08-07 14:27:41,799 pool-4-thread-1 DEBUG Using configurationFactory org.apache.logging.log4j.core.config.ConfigurationFactory$Factory@352be98e
2025-08-07T14:27:41.803535Z | 2025-08-07 14:27:41,803 pool-4-thread-1 DEBUG uri does not represent a local file: jar:file:/opt/krista/var/lib/media_ws_13b75b82-e889-41bc-a653-c071f5ad3489.jar!/log4j2.xml
2025-08-07T14:27:41.805483Z | 2025-08-07 14:27:41,805 pool-4-thread-1 DEBUG PluginManager 'Lookup' found 16 plugins
2025-08-07T14:27:41.807414Z | 2025-08-07 14:27:41,807 pool-4-thread-1 DEBUG Closing JarURLInputStream sun.net.www.protocol.jar.JarURLConnection$JarURLInputStream@65e11d58
2025-08-07T14:27:41.814175Z | 2025-08-07 14:27:41,814 pool-4-thread-1 DEBUG null null initializing configuration XmlConfiguration[location=jar:file:/opt/krista/var/lib/media_ws_13b75b82-e889-41bc-a653-c071f5ad3489.jar!/log4j2.xml]
2025-08-07T14:27:41.816483Z | 2025-08-07 14:27:41,816 pool-4-thread-1 DEBUG PluginManager 'Core' found 130 plugins
2025-08-07T14:27:41.817503Z | 2025-08-07 14:27:41,817 pool-4-thread-1 DEBUG PluginManager 'Level' found 0 plugins
2025-08-07T14:27:41.819296Z | 2025-08-07 14:27:41,819 pool-4-thread-1 DEBUG PluginManager 'Lookup' found 16 plugins
2025-08-07T14:27:41.820813Z | 2025-08-07 14:27:41,820 pool-4-thread-1 DEBUG Building Plugin[name=layout, class=org.apache.logging.log4j.core.layout.PatternLayout].
2025-08-07T14:27:41.823391Z | 2025-08-07 14:27:41,823 pool-4-thread-1 DEBUG PatternLayout$Builder(pattern="%d{yyyy-MM-dd HH:mm:ss} %-5p %c{1}:%L - %m%n", PatternSelector=null, Configuration(jar:file:/opt/krista/var/lib/media_ws_13b75b82-e889-41bc-a653-c071f5ad3489.jar!/log4j2.xml), Replace=null, charset="null", alwaysWriteExceptions="null", disableAnsi="null", noConsoleNoAnsi="null", header="null", footer="null")
2025-08-07T14:27:41.827743Z | 2025-08-07 14:27:41,827 pool-4-thread-1 DEBUG PluginManager 'Converter' found 45 plugins
2025-08-07T14:27:41.829113Z | 2025-08-07 14:27:41,829 pool-4-thread-1 DEBUG Building Plugin[name=appender, class=org.apache.logging.log4j.core.appender.ConsoleAppender].
2025-08-07T14:27:41.830893Z | 2025-08-07 14:27:41,830 pool-4-thread-1 DEBUG ConsoleAppender$Builder(target="SYSTEM_OUT", follow="null", direct="null", bufferedIo="null", bufferSize="null", immediateFlush="null", ignoreExceptions="null", PatternLayout(%d{yyyy-MM-dd HH:mm:ss} %-5p %c{1}:%L - %m%n), name="console", Configuration(jar:file:/opt/krista/var/lib/media_ws_13b75b82-e889-41bc-a653-c071f5ad3489.jar!/log4j2.xml), Filter=null, ={})
2025-08-07T14:27:41.843881Z | 2025-08-07 14:27:41,843 pool-4-thread-1 DEBUG Building Plugin[name=appenders, class=org.apache.logging.log4j.core.config.AppendersPlugin].
2025-08-07T14:27:41.845966Z | 2025-08-07 14:27:41,845 pool-4-thread-1 DEBUG createAppenders(={console})
2025-08-07T14:27:41.846881Z | 2025-08-07 14:27:41,846 pool-4-thread-1 DEBUG Building Plugin[name=AppenderRef, class=org.apache.logging.log4j.core.config.AppenderRef].
2025-08-07T14:27:41.848498Z | 2025-08-07 14:27:41,848 pool-4-thread-1 DEBUG createAppenderRef(ref="console", level="null", Filter=null)
2025-08-07T14:27:41.849679Z | 2025-08-07 14:27:41,849 pool-4-thread-1 DEBUG Building Plugin[name=root, class=org.apache.logging.log4j.core.config.LoggerConfig$RootLogger].
2025-08-07T14:27:41.851435Z | 2025-08-07 14:27:41,851 pool-4-thread-1 DEBUG LoggerConfig$RootLogger$Builder(additivity="null", level="TRACE", levelAndRefs="null", includeLocation="null", ={console}, ={}, Configuration(jar:file:/opt/krista/var/lib/media_ws_13b75b82-e889-41bc-a653-c071f5ad3489.jar!/log4j2.xml), Filter=null)
2025-08-07T14:27:41.854396Z | 2025-08-07 14:27:41,854 pool-4-thread-1 DEBUG Building Plugin[name=AppenderRef, class=org.apache.logging.log4j.core.config.AppenderRef].
2025-08-07T14:27:41.856118Z | 2025-08-07 14:27:41,855 pool-4-thread-1 DEBUG createAppenderRef(ref="console", level="null", Filter=null)
2025-08-07T14:27:41.857307Z | 2025-08-07 14:27:41,857 pool-4-thread-1 DEBUG Building Plugin[name=logger, class=org.apache.logging.log4j.core.config.LoggerConfig].
2025-08-07T14:27:41.859002Z | 2025-08-07 14:27:41,858 pool-4-thread-1 DEBUG LoggerConfig$Builder(additivity="false", level="DEBUG", levelAndRefs="null", name="com.kristasoft.extensions", includeLocation="null", ={console}, ={}, Configuration(jar:file:/opt/krista/var/lib/media_ws_13b75b82-e889-41bc-a653-c071f5ad3489.jar!/log4j2.xml), Filter=null)
2025-08-07T14:27:41.862303Z | 2025-08-07 14:27:41,862 pool-4-thread-1 DEBUG Building Plugin[name=loggers, class=org.apache.logging.log4j.core.config.LoggersPlugin].
2025-08-07T14:27:41.863905Z | 2025-08-07 14:27:41,863 pool-4-thread-1 DEBUG createLoggers(={root, com.kristasoft.extensions})
2025-08-07T14:27:41.865127Z | 2025-08-07 14:27:41,865 pool-4-thread-1 DEBUG Configuration XmlConfiguration[location=jar:file:/opt/krista/var/lib/media_ws_13b75b82-e889-41bc-a653-c071f5ad3489.jar!/log4j2.xml] initialized
2025-08-07T14:27:41.868044Z | 2025-08-07 14:27:41,867 pool-4-thread-1 DEBUG Starting configuration XmlConfiguration[location=jar:file:/opt/krista/var/lib/media_ws_13b75b82-e889-41bc-a653-c071f5ad3489.jar!/log4j2.xml]
2025-08-07T14:27:41.870642Z | 2025-08-07 14:27:41,870 pool-4-thread-1 DEBUG Started configuration XmlConfiguration[location=jar:file:/opt/krista/var/lib/media_ws_13b75b82-e889-41bc-a653-c071f5ad3489.jar!/log4j2.xml] OK.
2025-08-07T14:27:41.873225Z | 2025-08-07 14:27:41,873 pool-4-thread-1 DEBUG Shutting down OutputStreamManager SYSTEM_OUT.false.false-2
2025-08-07T14:27:41.874699Z | 2025-08-07 14:27:41,874 pool-4-thread-1 DEBUG OutputStream closed
2025-08-07T14:27:41.875786Z | 2025-08-07 14:27:41,875 pool-4-thread-1 DEBUG Shut down OutputStreamManager SYSTEM_OUT.false.false-2, all resources released: true
2025-08-07T14:27:41.877545Z | 2025-08-07 14:27:41,877 pool-4-thread-1 DEBUG Appender DefaultConsole-2 stopped with status true
2025-08-07T14:27:41.878677Z | 2025-08-07 14:27:41,878 pool-4-thread-1 DEBUG Stopped org.apache.logging.log4j.core.config.DefaultConfiguration@3f33d8b6 OK
2025-08-07T14:27:41.882901Z | 2025-08-07 14:27:41,882 pool-4-thread-1 DEBUG Registering MBean org.apache.logging.log4j2:type=55054057
2025-08-07T14:27:41.887130Z | 2025-08-07 14:27:41,886 pool-4-thread-1 DEBUG Registering MBean org.apache.logging.log4j2:type=55054057,component=StatusLogger
2025-08-07T14:27:41.889404Z | 2025-08-07 14:27:41,889 pool-4-thread-1 DEBUG Registering MBean org.apache.logging.log4j2:type=55054057,component=ContextSelector
2025-08-07T14:27:41.891661Z | 2025-08-07 14:27:41,891 pool-4-thread-1 DEBUG Registering MBean org.apache.logging.log4j2:type=55054057,component=Loggers,name=
2025-08-07T14:27:41.893498Z | 2025-08-07 14:27:41,893 pool-4-thread-1 DEBUG Registering MBean org.apache.logging.log4j2:type=55054057,component=Loggers,name=com.kristasoft.extensions
2025-08-07T14:27:41.895877Z | 2025-08-07 14:27:41,895 pool-4-thread-1 DEBUG Registering MBean org.apache.logging.log4j2:type=55054057,component=Appenders,name=console
2025-08-07T14:27:41.897648Z | 2025-08-07 14:27:41,897 pool-4-thread-1 DEBUG Reconfiguration complete for context[name=55054057] at URI jar:file:/opt/krista/var/lib/media_ws_13b75b82-e889-41bc-a653-c071f5ad3489.jar!/log4j2.xml (org.apache.logging.log4j.core.LoggerContext@6e0b2f0d) with optional ClassLoader: null
2025-08-07T14:27:41.900412Z | 2025-08-07 14:27:41,900 pool-4-thread-1 DEBUG Shutdown hook enabled. Registering a new one.
2025-08-07T14:27:41.901469Z | 2025-08-07 14:27:41,901 pool-4-thread-1 DEBUG LoggerContext[name=55054057, org.apache.logging.log4j.core.LoggerContext@6e0b2f0d] started OK.
2025-08-07T14:27:42.106644Z | 2025-08-07 14:27:42 DEBUG PackageRelationshipCollection:307 - Parsing relationship: /customXml/_rels/item1.xml.rels
2025-08-07T14:27:42.110653Z | 2025-08-07 14:27:42 DEBUG PackageRelationshipCollection:307 - Parsing relationship: /customXml/_rels/item2.xml.rels
2025-08-07T14:27:42.121946Z | 2025-08-07 14:27:42 DEBUG PackageRelationshipCollection:307 - Parsing relationship: /xl/_rels/workbook.xml.rels
2025-08-07T14:27:42.126666Z | 2025-08-07 14:27:42 DEBUG PackageRelationshipCollection:307 - Parsing relationship: /xl/worksheets/_rels/sheet1.xml.rels
2025-08-07T14:27:42.129387Z | 2025-08-07 14:27:42 DEBUG PackageRelationshipCollection:307 - Parsing relationship: /xl/worksheets/_rels/sheet2.xml.rels
2025-08-07T14:27:42.132086Z | 2025-08-07 14:27:42 DEBUG PackageRelationshipCollection:307 - Parsing relationship: /xl/worksheets/_rels/sheet3.xml.rels
2025-08-07T14:27:42.134568Z | 2025-08-07 14:27:42 DEBUG PackageRelationshipCollection:307 - Parsing relationship: /xl/worksheets/_rels/sheet4.xml.rels
2025-08-07T14:27:42.137063Z | 2025-08-07 14:27:42 DEBUG PackageRelationshipCollection:307 - Parsing relationship: /xl/worksheets/_rels/sheet5.xml.rels
2025-08-07T14:27:42.157892Z | 2025-08-07 14:27:42 DEBUG PackageRelationshipCollection:307 - Parsing relationship: /_rels/.rels
2025-08-07T14:27:42.259623Z | 2025-08-07 14:27:42 DEBUG POIXMLFactory:65 - using default POIXMLDocumentPart for http://schemas.openxmlformats.org/officeDocument/2006/relationships/customXml
2025-08-07T14:27:42.261389Z | 2025-08-07 14:27:42 DEBUG POIXMLFactory:65 - using default POIXMLDocumentPart for http://schemas.openxmlformats.org/officeDocument/2006/relationships/customXml
2025-08-07T14:27:42.312719Z | 2025-08-07 14:27:42 TRACE XBeanDebug:197 - Loading type system org.apache.poi.schemas.ooxml.system.ooxml
2025-08-07T14:27:42.316248Z | 2025-08-07 14:27:42 TRACE XBeanDebug:197 - Loading type system org.apache.xmlbeans.metadata.system.sXMLCONFIG
2025-08-07T14:27:42.317728Z | 2025-08-07 14:27:42 TRACE XBeanDebug:197 - Loading type system org.apache.xmlbeans.metadata.system.sXMLLANG
2025-08-07T14:27:42.319072Z | 2025-08-07 14:27:42 TRACE XBeanDebug:197 - Loading type system org.apache.xmlbeans.metadata.system.sXMLSCHEMA
2025-08-07T14:27:42.320446Z | 2025-08-07 14:27:42 TRACE XBeanDebug:197 - Loading type system org.apache.xmlbeans.metadata.system.sXMLTOOLS
2025-08-07T14:27:42.322025Z | 2025-08-07 14:27:42 TRACE XBeanDebug:235 - Reading unresolved handles for type system org.apache.xmlbeans.metadata.system.sXMLTOOLS
2025-08-07T14:27:42.338887Z | 2025-08-07 14:27:42 TRACE XBeanDebug:207 - Finished loading type system org.apache.xmlbeans.metadata.system.sXMLTOOLS
2025-08-07T14:27:42.340331Z | 2025-08-07 14:27:42 TRACE XBeanDebug:235 - Reading unresolved handles for type system org.apache.xmlbeans.metadata.system.sXMLSCHEMA
2025-08-07T14:27:42.349996Z | 2025-08-07 14:27:42 TRACE XBeanDebug:207 - Finished loading type system org.apache.xmlbeans.metadata.system.sXMLSCHEMA
2025-08-07T14:27:42.351522Z | 2025-08-07 14:27:42 TRACE XBeanDebug:235 - Reading unresolved handles for type system org.apache.xmlbeans.metadata.system.sXMLLANG
2025-08-07T14:27:42.353481Z | 2025-08-07 14:27:42 TRACE XBeanDebug:207 - Finished loading type system org.apache.xmlbeans.metadata.system.sXMLLANG
2025-08-07T14:27:42.354842Z | 2025-08-07 14:27:42 TRACE XBeanDebug:235 - Reading unresolved handles for type system org.apache.xmlbeans.metadata.system.sXMLCONFIG
2025-08-07T14:27:42.356920Z | 2025-08-07 14:27:42 TRACE XBeanDebug:207 - Finished loading type system org.apache.xmlbeans.metadata.system.sXMLCONFIG
2025-08-07T14:27:42.358323Z | 2025-08-07 14:27:42 TRACE XBeanDebug:235 - Reading unresolved handles for type system org.apache.poi.schemas.ooxml.system.ooxml
2025-08-07T14:27:42.438171Z | 2025-08-07 14:27:42 TRACE XBeanDebug:207 - Finished loading type system org.apache.poi.schemas.ooxml.system.ooxml
2025-08-07T14:27:42.439831Z | 2025-08-07 14:27:42 TRACE XBeanDebug:939 - Resolving type for handle themefd26doctype
2025-08-07T14:27:42.494640Z | 2025-08-07 14:27:42 TRACE XBeanDebug:939 - Resolving type for handle stylesheet5d8bdoctype
2025-08-07T14:27:42.506338Z | 2025-08-07 14:27:42 TRACE XBeanDebug:939 - Resolving type for handle ctstylesheet4257type
2025-08-07T14:27:42.511197Z | 2025-08-07 14:27:42 TRACE XBeanDebug:939 - Resolving type for handle ctnumfmtsb58btype
2025-08-07T14:27:42.513728Z | 2025-08-07 14:27:42 TRACE XBeanDebug:939 - Resolving type for handle ctnumfmt3870type
2025-08-07T14:27:42.515542Z | 2025-08-07 14:27:42 TRACE XBeanDebug:939 - Resolving type for handle stnumfmtid76fbtype
2025-08-07T14:27:42.520522Z | 2025-08-07 14:27:42 TRACE XBeanDebug:939 - Resolving type for handle stxstringf179type
2025-08-07T14:27:42.522834Z | 2025-08-07 14:27:42 TRACE XBeanDebug:939 - Resolving type for handle ctfonts6623type
2025-08-07T14:27:42.525976Z | 2025-08-07 14:27:42 TRACE XBeanDebug:939 - Resolving type for handle ctfont14d8type
2025-08-07T14:27:42.532284Z | 2025-08-07 14:27:42 TRACE XBeanDebug:939 - Resolving type for handle ctfills2c6ftype
2025-08-07T14:27:42.535190Z | 2025-08-07 14:27:42 TRACE XBeanDebug:939 - Resolving type for handle ctfill550ctype
2025-08-07T14:27:42.537705Z | 2025-08-07 14:27:42 TRACE XBeanDebug:939 - Resolving type for handle ctborders0d66type
2025-08-07T14:27:42.540375Z | 2025-08-07 14:27:42 TRACE XBeanDebug:939 - Resolving type for handle ctborderf935type
2025-08-07T14:27:42.544234Z | 2025-08-07 14:27:42 TRACE XBeanDebug:939 - Resolving type for handle ctcellxfs1322type
2025-08-07T14:27:42.546974Z | 2025-08-07 14:27:42 TRACE XBeanDebug:939 - Resolving type for handle ctxf97f7type
2025-08-07T14:27:42.551214Z | 2025-08-07 14:27:42 TRACE XBeanDebug:939 - Resolving type for handle ctcellstylexfsa81ftype
2025-08-07T14:27:42.553454Z | 2025-08-07 14:27:42 TRACE XBeanDebug:939 - Resolving type for handle ctdxfsb26atype
2025-08-07T14:27:42.556088Z | 2025-08-07 14:27:42 TRACE XBeanDebug:939 - Resolving type for handle ctdxfa3b1type
2025-08-07T14:27:42.558569Z | 2025-08-07 14:27:42 TRACE XBeanDebug:939 - Resolving type for handle cttablestyles872ftype
2025-08-07T14:27:42.561758Z | 2025-08-07 14:27:42 TRACE XBeanDebug:939 - Resolving type for handle sstf81fdoctype
2025-08-07T14:27:42.633279Z | 2025-08-07 14:27:42 TRACE XBeanDebug:939 - Resolving type for handle ctsst44f3type
2025-08-07T14:27:42.637497Z | 2025-08-07 14:27:42 TRACE XBeanDebug:939 - Resolving type for handle ctrsta472type
2025-08-07T14:27:43.018832Z | 2025-08-07 14:27:43 TRACE XBeanDebug:939 - Resolving type for handle calcchainfc37doctype
2025-08-07T14:27:43.031617Z | 2025-08-07 14:27:43 TRACE XBeanDebug:939 - Resolving type for handle ctcalcchain5a0btype
2025-08-07T14:27:43.034059Z | 2025-08-07 14:27:43 DEBUG POIXMLFactory:65 - using default POIXMLDocumentPart for http://schemas.openxmlformats.org/officeDocument/2006/relationships/printerSettings
2025-08-07T14:27:43.036109Z | 2025-08-07 14:27:43 DEBUG POIXMLFactory:65 - using default POIXMLDocumentPart for http://schemas.openxmlformats.org/officeDocument/2006/relationships/customXmlProps
2025-08-07T14:27:43.038177Z | 2025-08-07 14:27:43 DEBUG POIXMLFactory:65 - using default POIXMLDocumentPart for http://schemas.openxmlformats.org/officeDocument/2006/relationships/customXmlProps
2025-08-07T14:27:43.040081Z | 2025-08-07 14:27:43 DEBUG POIXMLFactory:65 - using default POIXMLDocumentPart for http://schemas.openxmlformats.org/officeDocument/2006/relationships/printerSettings
2025-08-07T14:27:43.042032Z | 2025-08-07 14:27:43 DEBUG POIXMLFactory:65 - using default POIXMLDocumentPart for http://schemas.openxmlformats.org/officeDocument/2006/relationships/printerSettings
2025-08-07T14:27:43.044544Z | 2025-08-07 14:27:43 DEBUG POIXMLFactory:65 - using default POIXMLDocumentPart for http://schemas.openxmlformats.org/officeDocument/2006/relationships/printerSettings
2025-08-07T14:27:43.047285Z | 2025-08-07 14:27:43 DEBUG POIXMLFactory:65 - using default POIXMLDocumentPart for http://schemas.openxmlformats.org/officeDocument/2006/relationships/printerSettings
2025-08-07T14:27:43.049837Z | 2025-08-07 14:27:43 TRACE XBeanDebug:939 - Resolving type for handle workbookec17doctype
2025-08-07T14:27:43.056066Z | 2025-08-07 14:27:43 TRACE XBeanDebug:939 - Resolving type for handle ctworkbook83c3type
2025-08-07T14:27:43.061913Z | 2025-08-07 14:27:43 TRACE XBeanDebug:939 - Resolving type for handle ctsheets49fdtype
2025-08-07T14:27:43.064587Z | 2025-08-07 14:27:43 TRACE XBeanDebug:939 - Resolving type for handle ctsheet4dbetype
2025-08-07T14:27:43.067444Z | 2025-08-07 14:27:43 TRACE XBeanDebug:939 - Resolving type for handle strelationshipid1e94type
2025-08-07T14:27:43.069789Z | 2025-08-07 14:27:43 TRACE XBeanDebug:939 - Resolving type for handle worksheetf539doctype
2025-08-07T14:27:43.730414Z | 2025-08-07 14:27:43 TRACE XBeanDebug:939 - Resolving type for handle ctworksheet530dtype
2025-08-07T14:27:43.742381Z | 2025-08-07 14:27:43 TRACE XBeanDebug:939 - Resolving type for handle ctcols627ctype
2025-08-07T14:27:43.748155Z | 2025-08-07 14:27:43 TRACE XBeanDebug:939 - Resolving type for handle ctcola95ftype
2025-08-07T14:27:43.784218Z | 2025-08-07 14:27:43 TRACE XBeanDebug:939 - Resolving type for handle ctsheetdata8408type
2025-08-07T14:27:43.787621Z | 2025-08-07 14:27:43 TRACE XBeanDebug:939 - Resolving type for handle ctrowdd39type
2025-08-07T14:27:43.803401Z | 2025-08-07 14:27:43 TRACE XBeanDebug:939 - Resolving type for handle ctcell842btype
2025-08-07T14:27:43.812208Z | 2025-08-07 14:27:43 TRACE XBeanDebug:939 - Resolving type for handle stcellrefe4e0type
2025-08-07T14:27:44.675124Z | 2025-08-07 14:27:44 TRACE XBeanDebug:939 - Resolving type for handle ctcellformula3583type
2025-08-07T14:27:44.679970Z | 2025-08-07 14:27:44 TRACE XBeanDebug:939 - Resolving type for handle stcellformulatypee2cdtype
2025-08-07T14:27:44.687282Z | 2025-08-07 14:27:44 TRACE XBeanDebug:939 - Resolving type for handle stref90a2type
2025-08-07T14:27:45.568136Z | 2025-08-07 14:27:45 TRACE XBeanDebug:939 - Resolving type for handle ctdefinednamesce48type
2025-08-07T14:27:45.571876Z | 2025-08-07 14:27:45 TRACE XBeanDebug:939 - Resolving type for handle ctdefinedname9413type
2025-08-07T14:27:45.577081Z | 2025-08-07 14:27:45 INFO  ExcelReader:106 - Excel file validation successful. Sheet 'Detail' found with 4791 rows
2025-08-07T14:27:45.578394Z | 2025-08-07 14:27:45 INFO  ExcelReader:43 - Reading Excel file: 01.30.2025_Stock Status 1.xlsx, sheet: Detail, hasHeaders: true, mappings: 43
2025-08-07T14:27:45.679557Z | 2025-08-07 14:27:45 DEBUG PackageRelationshipCollection:307 - Parsing relationship: /customXml/_rels/item1.xml.rels
2025-08-07T14:27:45.691693Z | 2025-08-07 14:27:45 DEBUG PackageRelationshipCollection:307 - Parsing relationship: /customXml/_rels/item2.xml.rels
2025-08-07T14:27:45.696198Z | 2025-08-07 14:27:45 DEBUG PackageRelationshipCollection:307 - Parsing relationship: /xl/_rels/workbook.xml.rels
2025-08-07T14:27:45.699792Z | 2025-08-07 14:27:45 DEBUG PackageRelationshipCollection:307 - Parsing relationship: /xl/worksheets/_rels/sheet1.xml.rels
2025-08-07T14:27:45.702190Z | 2025-08-07 14:27:45 DEBUG PackageRelationshipCollection:307 - Parsing relationship: /xl/worksheets/_rels/sheet2.xml.rels
2025-08-07T14:27:45.704447Z | 2025-08-07 14:27:45 DEBUG PackageRelationshipCollection:307 - Parsing relationship: /xl/worksheets/_rels/sheet3.xml.rels
2025-08-07T14:27:45.706526Z | 2025-08-07 14:27:45 DEBUG PackageRelationshipCollection:307 - Parsing relationship: /xl/worksheets/_rels/sheet4.xml.rels
2025-08-07T14:27:45.708372Z | 2025-08-07 14:27:45 DEBUG PackageRelationshipCollection:307 - Parsing relationship: /xl/worksheets/_rels/sheet5.xml.rels
2025-08-07T14:27:45.710114Z | 2025-08-07 14:27:45 DEBUG PackageRelationshipCollection:307 - Parsing relationship: /_rels/.rels
2025-08-07T14:27:45.712013Z | 2025-08-07 14:27:45 DEBUG POIXMLFactory:65 - using default POIXMLDocumentPart for http://schemas.openxmlformats.org/officeDocument/2006/relationships/customXml
2025-08-07T14:27:45.713722Z | 2025-08-07 14:27:45 DEBUG POIXMLFactory:65 - using default POIXMLDocumentPart for http://schemas.openxmlformats.org/officeDocument/2006/relationships/customXml
2025-08-07T14:27:46.001698Z | 2025-08-07 14:27:46 DEBUG POIXMLFactory:65 - using default POIXMLDocumentPart for http://schemas.openxmlformats.org/officeDocument/2006/relationships/printerSettings
2025-08-07T14:27:46.003468Z | 2025-08-07 14:27:46 DEBUG POIXMLFactory:65 - using default POIXMLDocumentPart for http://schemas.openxmlformats.org/officeDocument/2006/relationships/customXmlProps
2025-08-07T14:27:46.005212Z | 2025-08-07 14:27:46 DEBUG POIXMLFactory:65 - using default POIXMLDocumentPart for http://schemas.openxmlformats.org/officeDocument/2006/relationships/customXmlProps
2025-08-07T14:27:46.007522Z | 2025-08-07 14:27:46 DEBUG POIXMLFactory:65 - using default POIXMLDocumentPart for http://schemas.openxmlformats.org/officeDocument/2006/relationships/printerSettings
2025-08-07T14:27:46.009739Z | 2025-08-07 14:27:46 DEBUG POIXMLFactory:65 - using default POIXMLDocumentPart for http://schemas.openxmlformats.org/officeDocument/2006/relationships/printerSettings
2025-08-07T14:27:46.011953Z | 2025-08-07 14:27:46 DEBUG POIXMLFactory:65 - using default POIXMLDocumentPart for http://schemas.openxmlformats.org/officeDocument/2006/relationships/printerSettings
2025-08-07T14:27:46.014223Z | 2025-08-07 14:27:46 DEBUG POIXMLFactory:65 - using default POIXMLDocumentPart for http://schemas.openxmlformats.org/officeDocument/2006/relationships/printerSettings
2025-08-07T14:27:47.368100Z | 2025-08-07 14:27:47 DEBUG JerseyHttpHandler:101 - Got event for channel '21f9eee7' : IdleStateEvent(ALL_IDLE, first)
2025-08-07T14:27:47.369868Z | 2025-08-07 14:27:47 DEBUG JerseyHttpHandler:107 - Closing an idle connection after event: IdleStateEvent(ALL_IDLE, first) on channel: 21f9eee7
2025-08-07T14:27:47.371971Z | 2025-08-07 14:27:47 DEBUG ChannelTracker:150 - localhost:42675: Channel closed: 21f9eee7
2025-08-07T14:27:47.374221Z | 2025-08-07 14:27:47 DEBUG ConnectionCounter:28 - Connections-- (4 -> 3) : 21f9eee7
2025-08-07T14:27:47.375512Z | 2025-08-07 14:27:47 DEBUG MaxConnectionHandler:86 - Removing connection: 21f9eee7
2025-08-07T14:27:47.390478Z | 2025-08-07 14:27:47 DEBUG JerseyHttpHandler:101 - Got event for channel '7ffd1d10' : IdleStateEvent(ALL_IDLE, first)
2025-08-07T14:27:47.392093Z | 2025-08-07 14:27:47 DEBUG JerseyHttpHandler:107 - Closing an idle connection after event: IdleStateEvent(ALL_IDLE, first) on channel: 7ffd1d10
2025-08-07T14:27:47.394015Z | 2025-08-07 14:27:47 DEBUG ChannelTracker:150 - localhost:42675: Channel closed: 7ffd1d10
2025-08-07T14:27:47.395571Z | 2025-08-07 14:27:47 DEBUG ConnectionCounter:28 - Connections-- (3 -> 2) : 7ffd1d10
2025-08-07T14:27:47.396757Z | 2025-08-07 14:27:47 DEBUG MaxConnectionHandler:86 - Removing connection: 7ffd1d10
2025-08-07T14:27:47.536344Z | 2025-08-07 14:27:47 INFO  ExcelReader:59 - Processing 4790 rows starting from row 1
2025-08-07T14:27:47.538971Z | 2025-08-07 14:27:47 TRACE XBeanDebug:939 - Resolving type for handle stcelltypebf95type
2025-08-07T14:27:47.544924Z | 2025-08-07 14:27:47 TRACE XBeanDebug:939 - Resolving type for handle stcellstylexfid70c7type
2025-08-07T14:27:47.549578Z | 2025-08-07 14:27:47 TRACE XBeanDebug:939 - Resolving type for handle ctworkbookpr03a5type
2025-08-07T14:27:48.600538Z | 2025-08-07 14:27:48 INFO  ExcelReader:83 - Successfully read 4790 data rows from Excel file
2025-08-07T14:27:48.601655Z | 2025-08-07 14:27:48 INFO  DatabaseWriter:41 - Writing 4790 rows to table 'stock_status_detail' with load identifier 'LOAD_1754576858782_0129ac25'
2025-08-07T14:27:48.935320Z | 2025-08-07 14:27:48 DEBUG DatabaseValidator:116 - Found 46 columns for table 'stock_status_detail'
2025-08-07T14:27:48.937636Z | 2025-08-07 14:27:48 INFO  DatabaseWriter:55 - Table 'stock_status_detail' does not have load_identifier column
2025-08-07T14:27:48.939381Z | 2025-08-07 14:27:48 DEBUG DatabaseWriter:60 - Generated SQL: INSERT INTO stock_status_detail (branch, branch_des, part_num, description, g_l_class, prod_type, prod_sub_type, cust_sup_owned, brand_owner, primary_uom, qty_on_hand, qty_on_hold, so_commitment, wo_commitment, qty_inspect_transit, qty_available, std_cost, curr_code, ext_value, qty_po, qty_wo, location, lot, hold_code, supplier_lot_num, memo_lot_1, memo_lot_2, memo_lot_3, based_on_date, lot_effective_date, lot_expiry_date, last_receipt_prod_date, fg_using_component, qty_on_hand_alt, qty_on_hold_alt, qty_avail_alt, uom_alt, pallet_count, cust_vendor_part_num, legacy_item_num, stack_limit, flammable, last_activity) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
2025-08-07T14:27:50.314260Z | 2025-08-07 14:27:50 DEBUG JerseyHttpHandler:101 - Got event for channel '7e6e647e' : IdleStateEvent(ALL_IDLE, first)
2025-08-07T14:27:50.315482Z | 2025-08-07 14:27:50 DEBUG JerseyHttpHandler:107 - Closing an idle connection after event: IdleStateEvent(ALL_IDLE, first) on channel: 7e6e647e
2025-08-07T14:27:50.316978Z | 2025-08-07 14:27:50 DEBUG ChannelTracker:150 - localhost:42675: Channel closed: 7e6e647e
2025-08-07T14:27:50.318198Z | 2025-08-07 14:27:50 DEBUG ConnectionCounter:28 - Connections-- (2 -> 1) : 7e6e647e
2025-08-07T14:27:50.319068Z | 2025-08-07 14:27:50 DEBUG MaxConnectionHandler:86 - Removing connection: 7e6e647e
2025-08-07T14:27:54.853280Z | 2025-08-07 14:27:54 DEBUG ChannelTracker:45 - localhost:42675: Channel opened: b7c81a2c
2025-08-07T14:27:54.854247Z | 2025-08-07 14:27:54 DEBUG JaxrsHttpChannelInitializer:48 - Init channel: b7c81a2c
2025-08-07T14:27:54.855854Z | 2025-08-07 14:27:54 DEBUG ConnectionCounter:21 - Connections++ (1 -> 2) : b7c81a2c
2025-08-07T14:27:54.856712Z | 2025-08-07 14:27:54 DEBUG MaxConnectionHandler:49 - Adding connection: b7c81a2c
2025-08-07T14:27:54.861477Z | 2025-08-07 14:27:54 DEBUG JerseyHttpHandler:46 - Received on b7c81a2c: DefaultHttpRequest
2025-08-07T14:27:54.862434Z | 2025-08-07 14:27:54 DEBUG JerseyHttpHandler:48 - Got HttpRequest on b7c81a2c
2025-08-07T14:27:54.863233Z | 2025-08-07 14:27:54 DEBUG ChannelTracker:85 - localhost:42675: Channel got active: b7c81a2c
2025-08-07T14:27:54.864183Z | 2025-08-07 14:27:54 DEBUG MaxConnectionHandler:94 - Moving connection from idle to busy: b7c81a2c
2025-08-07T14:27:54.865880Z | 2025-08-07 14:27:54 DEBUG JerseyHttpHandler:46 - Received on b7c81a2c:
2025-08-07T14:27:54.866674Z | 2025-08-07 14:27:54 DEBUG JerseyHttpHandler:76 - Got HttpContent on b7c81a2c
2025-08-07T14:27:54.867547Z | 2025-08-07 14:27:54 DEBUG ChunkedInputStream:248 - StreamID: 0670cbcb-ee04-4458-9a7b-f7635c7c7b1b - Content #1 Received: EmptyLastHttpContent
2025-08-07T14:27:54.868956Z | 2025-08-07 14:27:54 DEBUG ChunkedInputStream:262 - StreamID: 0670cbcb-ee04-4458-9a7b-f7635c7c7b1b - Last content received
2025-08-07T14:27:54.870603Z | 2025-08-07 14:27:54 DEBUG JerseyHttpHandler:92 - Got LastHttpContent on b7c81a2c
2025-08-07T14:27:54.874031Z | 2025-08-07 14:27:54 DEBUG ChannelTracker:115 - localhost:42675: Channel got inactive: b7c81a2c
2025-08-07T14:27:54.875164Z | 2025-08-07 14:27:54 DEBUG ServerRequestTracker:203 - SUCCESS: localhost:42675 [9] GET http://localhost:42675/process/monitor/high/memory: 200 (0.01s)
2025-08-07T14:27:54.876869Z | 2025-08-07 14:27:54 DEBUG ContainerRequestProcessor:95 - StreamID: 0670cbcb-ee04-4458-9a7b-f7635c7c7b1b - Closing ChunkedInputStream for channel: b7c81a2c, Thread: netty://localhost:42675/worker-5, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@6a608950
2025-08-07T14:27:54.879539Z | 2025-08-07 14:27:54 DEBUG ChunkedInputStream:297 - StreamID: 0670cbcb-ee04-4458-9a7b-f7635c7c7b1b - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.JerseyHttpHandler.removeProcessor(JerseyHttpHandler.java:122) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:305) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <-
2025-08-07T14:27:54.888136Z | 2025-08-07 14:27:54 DEBUG ChunkedInputStream:298 - StreamID: 0670cbcb-ee04-4458-9a7b-f7635c7c7b1b - Thread netty://localhost:42675/worker-5 starting close at 1754576874888
2025-08-07T14:27:54.889781Z | 2025-08-07 14:27:54 DEBUG ChunkedInputStream:303 - StreamID: 0670cbcb-ee04-4458-9a7b-f7635c7c7b1b - Closing stream as end reached
2025-08-07T14:27:54.891092Z | 2025-08-07 14:27:54 DEBUG MaxConnectionHandler:102 - Moving connection from busy to idle: b7c81a2c
2025-08-07T14:27:54.892136Z | 2025-08-07 14:27:54 DEBUG ContainerRequestProcessor:318 - Calling closeChunkedInputStream() from writeLast finally block for channel: b7c81a2c
2025-08-07T14:27:54.893542Z | 2025-08-07 14:27:54 DEBUG ContainerRequestProcessor:95 - StreamID: 0670cbcb-ee04-4458-9a7b-f7635c7c7b1b - Closing ChunkedInputStream for channel: b7c81a2c, Thread: netty://localhost:42675/worker-5, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@6a608950
2025-08-07T14:27:54.896145Z | 2025-08-07 14:27:54 DEBUG ChunkedInputStream:297 - StreamID: 0670cbcb-ee04-4458-9a7b-f7635c7c7b1b - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:320) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <- io.netty.channel.nio.NioEventLoop.run(NioEventLoop.java:569) <-
2025-08-07T14:27:54.904416Z | 2025-08-07 14:27:54 DEBUG ChunkedInputStream:298 - StreamID: 0670cbcb-ee04-4458-9a7b-f7635c7c7b1b - Thread netty://localhost:42675/worker-5 starting close at 1754576874904
2025-08-07T14:27:54.906110Z | 2025-08-07 14:27:54 DEBUG ChunkedInputStream:303 - StreamID: 0670cbcb-ee04-4458-9a7b-f7635c7c7b1b - Closing stream as end reached
2025-08-07T14:27:54.907953Z | 2025-08-07 14:27:54 DEBUG JerseyHttpHandler:46 - Received on b7c81a2c: DefaultHttpRequest
2025-08-07T14:27:54.908883Z | 2025-08-07 14:27:54 DEBUG JerseyHttpHandler:48 - Got HttpRequest on b7c81a2c
2025-08-07T14:27:54.909677Z | 2025-08-07 14:27:54 DEBUG ChannelTracker:85 - localhost:42675: Channel got active: b7c81a2c
2025-08-07T14:27:54.910708Z | 2025-08-07 14:27:54 DEBUG MaxConnectionHandler:94 - Moving connection from idle to busy: b7c81a2c
2025-08-07T14:27:54.912129Z | 2025-08-07 14:27:54 DEBUG JerseyHttpHandler:46 - Received on b7c81a2c:
2025-08-07T14:27:54.912899Z | 2025-08-07 14:27:54 DEBUG JerseyHttpHandler:76 - Got HttpContent on b7c81a2c
2025-08-07T14:27:54.913702Z | 2025-08-07 14:27:54 DEBUG ChunkedInputStream:248 - StreamID: 811a8e85-dddb-4749-adbd-23354fa7e0a3 - Content #1 Received: EmptyLastHttpContent
2025-08-07T14:27:54.915077Z | 2025-08-07 14:27:54 DEBUG ChunkedInputStream:262 - StreamID: 811a8e85-dddb-4749-adbd-23354fa7e0a3 - Last content received
2025-08-07T14:27:54.916352Z | 2025-08-07 14:27:54 DEBUG JerseyHttpHandler:92 - Got LastHttpContent on b7c81a2c
2025-08-07T14:27:54.918377Z | 2025-08-07 14:27:54 DEBUG ChannelTracker:115 - localhost:42675: Channel got inactive: b7c81a2c
2025-08-07T14:27:54.919592Z | 2025-08-07 14:27:54 DEBUG ServerRequestTracker:203 - SUCCESS: localhost:42675 [10] GET http://localhost:42675/process/monitor/starvation: 200 (0.008s)
2025-08-07T14:27:54.921214Z | 2025-08-07 14:27:54 DEBUG ContainerRequestProcessor:95 - StreamID: 811a8e85-dddb-4749-adbd-23354fa7e0a3 - Closing ChunkedInputStream for channel: b7c81a2c, Thread: netty://localhost:42675/worker-5, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@12900646
2025-08-07T14:27:54.923800Z | 2025-08-07 14:27:54 DEBUG ChunkedInputStream:297 - StreamID: 811a8e85-dddb-4749-adbd-23354fa7e0a3 - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.JerseyHttpHandler.removeProcessor(JerseyHttpHandler.java:122) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:305) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <-
2025-08-07T14:27:54.932562Z | 2025-08-07 14:27:54 DEBUG ChunkedInputStream:298 - StreamID: 811a8e85-dddb-4749-adbd-23354fa7e0a3 - Thread netty://localhost:42675/worker-5 starting close at 1754576874932
2025-08-07T14:27:54.934236Z | 2025-08-07 14:27:54 DEBUG ChunkedInputStream:303 - StreamID: 811a8e85-dddb-4749-adbd-23354fa7e0a3 - Closing stream as end reached
2025-08-07T14:27:54.935550Z | 2025-08-07 14:27:54 DEBUG MaxConnectionHandler:102 - Moving connection from busy to idle: b7c81a2c
2025-08-07T14:27:54.936683Z | 2025-08-07 14:27:54 DEBUG ContainerRequestProcessor:318 - Calling closeChunkedInputStream() from writeLast finally block for channel: b7c81a2c
2025-08-07T14:27:54.938171Z | 2025-08-07 14:27:54 DEBUG ContainerRequestProcessor:95 - StreamID: 811a8e85-dddb-4749-adbd-23354fa7e0a3 - Closing ChunkedInputStream for channel: b7c81a2c, Thread: netty://localhost:42675/worker-5, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@12900646
2025-08-07T14:27:54.940750Z | 2025-08-07 14:27:54 DEBUG ChunkedInputStream:297 - StreamID: 811a8e85-dddb-4749-adbd-23354fa7e0a3 - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:320) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <- io.netty.channel.nio.NioEventLoop.run(NioEventLoop.java:566) <-
2025-08-07T14:27:54.949348Z | 2025-08-07 14:27:54 DEBUG ChunkedInputStream:298 - StreamID: 811a8e85-dddb-4749-adbd-23354fa7e0a3 - Thread netty://localhost:42675/worker-5 starting close at 1754576874948
2025-08-07T14:27:54.951143Z | 2025-08-07 14:27:54 DEBUG ChunkedInputStream:303 - StreamID: 811a8e85-dddb-4749-adbd-23354fa7e0a3 - Closing stream as end reached
2025-08-07T14:27:57.891552Z | 2025-08-07 14:27:57 DEBUG ChunkedInputStream:318 - StreamID: 0670cbcb-ee04-4458-9a7b-f7635c7c7b1b - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3026ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:27:57.907665Z | 2025-08-07 14:27:57 DEBUG ChunkedInputStream:318 - StreamID: 0670cbcb-ee04-4458-9a7b-f7635c7c7b1b - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3042ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:27:57.935821Z | 2025-08-07 14:27:57 DEBUG ChunkedInputStream:318 - StreamID: 811a8e85-dddb-4749-adbd-23354fa7e0a3 - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3024ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:27:57.952990Z | 2025-08-07 14:27:57 DEBUG ChunkedInputStream:318 - StreamID: 811a8e85-dddb-4749-adbd-23354fa7e0a3 - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3041ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:28:15.699438Z | 2025-08-07 14:28:15 WARN  DatabaseWriter:203 - Batch 1 partially failed: 0/100 records successful
2025-08-07T14:28:24.965983Z | 2025-08-07 14:28:24 DEBUG JerseyHttpHandler:101 - Got event for channel 'b7c81a2c' : IdleStateEvent(ALL_IDLE, first)
2025-08-07T14:28:24.967376Z | 2025-08-07 14:28:24 DEBUG JerseyHttpHandler:107 - Closing an idle connection after event: IdleStateEvent(ALL_IDLE, first) on channel: b7c81a2c
2025-08-07T14:28:24.969040Z | 2025-08-07 14:28:24 DEBUG ChannelTracker:150 - localhost:42675: Channel closed: b7c81a2c
2025-08-07T14:28:24.970400Z | 2025-08-07 14:28:24 DEBUG ConnectionCounter:28 - Connections-- (2 -> 1) : b7c81a2c
2025-08-07T14:28:24.971376Z | 2025-08-07 14:28:24 DEBUG MaxConnectionHandler:86 - Removing connection: b7c81a2c
2025-08-07T14:28:42.001234Z | 2025-08-07 14:28:42 WARN  DatabaseWriter:203 - Batch 2 partially failed: 0/100 records successful
2025-08-07T14:29:06.157135Z | 2025-08-07 14:29:06 WARN  DatabaseWriter:203 - Batch 3 partially failed: 15/100 records successful
2025-08-07T14:29:24.306943Z | 2025-08-07 14:29:24 WARN  DatabaseWriter:203 - Batch 4 partially failed: 35/100 records successful
2025-08-07T14:29:43.102407Z | 2025-08-07 14:29:43 WARN  DatabaseWriter:203 - Batch 5 partially failed: 37/100 records successful
2025-08-07T14:30:04.945495Z | 2025-08-07 14:30:04 WARN  DatabaseWriter:203 - Batch 6 partially failed: 25/100 records successful
2025-08-07T14:30:26.865449Z | 2025-08-07 14:30:26 WARN  DatabaseWriter:203 - Batch 7 partially failed: 29/100 records successful
2025-08-07T14:30:48.989235Z | 2025-08-07 14:30:48 WARN  DatabaseWriter:203 - Batch 8 partially failed: 26/100 records successful
2025-08-07T14:31:11.966364Z | 2025-08-07 14:31:11 WARN  DatabaseWriter:203 - Batch 9 partially failed: 18/100 records successful
2025-08-07T14:31:36.101433Z | 2025-08-07 14:31:36 WARN  DatabaseWriter:203 - Batch 10 partially failed: 14/100 records successful
2025-08-07T14:31:36.363514Z | 2025-08-07 14:31:36 DEBUG DatabaseWriter:157 - Committed batch 10 (every 10 batches)
2025-08-07T14:32:00.600648Z | 2025-08-07 14:32:00 WARN  DatabaseWriter:203 - Batch 11 partially failed: 12/100 records successful
2025-08-07T14:32:22.616684Z | 2025-08-07 14:32:22 WARN  DatabaseWriter:203 - Batch 12 partially failed: 27/100 records successful
2025-08-07T14:32:45.576417Z | 2025-08-07 14:32:45 WARN  DatabaseWriter:203 - Batch 13 partially failed: 20/100 records successful
2025-08-07T14:32:55.231195Z | 2025-08-07 14:32:55 DEBUG ChannelTracker:45 - localhost:42675: Channel opened: 2524efdd
2025-08-07T14:32:55.232129Z | 2025-08-07 14:32:55 DEBUG JaxrsHttpChannelInitializer:48 - Init channel: 2524efdd
2025-08-07T14:32:55.233725Z | 2025-08-07 14:32:55 DEBUG ConnectionCounter:21 - Connections++ (1 -> 2) : 2524efdd
2025-08-07T14:32:55.234615Z | 2025-08-07 14:32:55 DEBUG MaxConnectionHandler:49 - Adding connection: 2524efdd
2025-08-07T14:32:55.239216Z | 2025-08-07 14:32:55 DEBUG JerseyHttpHandler:46 - Received on 2524efdd: DefaultHttpRequest
2025-08-07T14:32:55.240133Z | 2025-08-07 14:32:55 DEBUG JerseyHttpHandler:48 - Got HttpRequest on 2524efdd
2025-08-07T14:32:55.240914Z | 2025-08-07 14:32:55 DEBUG ChannelTracker:85 - localhost:42675: Channel got active: 2524efdd
2025-08-07T14:32:55.241838Z | 2025-08-07 14:32:55 DEBUG MaxConnectionHandler:94 - Moving connection from idle to busy: 2524efdd
2025-08-07T14:32:55.243475Z | 2025-08-07 14:32:55 DEBUG JerseyHttpHandler:46 - Received on 2524efdd:
2025-08-07T14:32:55.244197Z | 2025-08-07 14:32:55 DEBUG JerseyHttpHandler:76 - Got HttpContent on 2524efdd
2025-08-07T14:32:55.244993Z | 2025-08-07 14:32:55 DEBUG ChunkedInputStream:248 - StreamID: d2789275-9bb2-4ddb-948c-e328451dc955 - Content #1 Received: EmptyLastHttpContent
2025-08-07T14:32:55.246408Z | 2025-08-07 14:32:55 DEBUG ChunkedInputStream:262 - StreamID: d2789275-9bb2-4ddb-948c-e328451dc955 - Last content received
2025-08-07T14:32:55.247585Z | 2025-08-07 14:32:55 DEBUG JerseyHttpHandler:92 - Got LastHttpContent on 2524efdd
2025-08-07T14:32:55.343238Z | 2025-08-07 14:32:55 DEBUG ChannelTracker:115 - localhost:42675: Channel got inactive: 2524efdd
2025-08-07T14:32:55.344305Z | 2025-08-07 14:32:55 DEBUG ServerRequestTracker:203 - SUCCESS: localhost:42675 [11] GET http://localhost:42675/process/monitor/high/memory: 200 (0.101s)
2025-08-07T14:32:55.345879Z | 2025-08-07 14:32:55 DEBUG ContainerRequestProcessor:95 - StreamID: d2789275-9bb2-4ddb-948c-e328451dc955 - Closing ChunkedInputStream for channel: 2524efdd, Thread: netty://localhost:42675/worker-6, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@7d6cda03
2025-08-07T14:32:55.348436Z | 2025-08-07 14:32:55 DEBUG ChunkedInputStream:297 - StreamID: d2789275-9bb2-4ddb-948c-e328451dc955 - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.JerseyHttpHandler.removeProcessor(JerseyHttpHandler.java:122) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:305) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <-
2025-08-07T14:32:55.356974Z | 2025-08-07 14:32:55 DEBUG ChunkedInputStream:298 - StreamID: d2789275-9bb2-4ddb-948c-e328451dc955 - Thread netty://localhost:42675/worker-6 starting close at 1754577175356
2025-08-07T14:32:55.358604Z | 2025-08-07 14:32:55 DEBUG ChunkedInputStream:303 - StreamID: d2789275-9bb2-4ddb-948c-e328451dc955 - Closing stream as end reached
2025-08-07T14:32:55.359911Z | 2025-08-07 14:32:55 DEBUG MaxConnectionHandler:102 - Moving connection from busy to idle: 2524efdd
2025-08-07T14:32:55.360961Z | 2025-08-07 14:32:55 DEBUG ContainerRequestProcessor:318 - Calling closeChunkedInputStream() from writeLast finally block for channel: 2524efdd
2025-08-07T14:32:55.362311Z | 2025-08-07 14:32:55 DEBUG ContainerRequestProcessor:95 - StreamID: d2789275-9bb2-4ddb-948c-e328451dc955 - Closing ChunkedInputStream for channel: 2524efdd, Thread: netty://localhost:42675/worker-6, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@7d6cda03
2025-08-07T14:32:55.364837Z | 2025-08-07 14:32:55 DEBUG ChunkedInputStream:297 - StreamID: d2789275-9bb2-4ddb-948c-e328451dc955 - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:320) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <- io.netty.channel.nio.NioEventLoop.run(NioEventLoop.java:569) <-
2025-08-07T14:32:55.373176Z | 2025-08-07 14:32:55 DEBUG ChunkedInputStream:298 - StreamID: d2789275-9bb2-4ddb-948c-e328451dc955 - Thread netty://localhost:42675/worker-6 starting close at 1754577175373
2025-08-07T14:32:55.374791Z | 2025-08-07 14:32:55 DEBUG ChunkedInputStream:303 - StreamID: d2789275-9bb2-4ddb-948c-e328451dc955 - Closing stream as end reached
2025-08-07T14:32:55.376823Z | 2025-08-07 14:32:55 DEBUG JerseyHttpHandler:46 - Received on 2524efdd: DefaultHttpRequest
2025-08-07T14:32:55.377716Z | 2025-08-07 14:32:55 DEBUG JerseyHttpHandler:48 - Got HttpRequest on 2524efdd
2025-08-07T14:32:55.378479Z | 2025-08-07 14:32:55 DEBUG ChannelTracker:85 - localhost:42675: Channel got active: 2524efdd
2025-08-07T14:32:55.379446Z | 2025-08-07 14:32:55 DEBUG MaxConnectionHandler:94 - Moving connection from idle to busy: 2524efdd
2025-08-07T14:32:55.381028Z | 2025-08-07 14:32:55 DEBUG JerseyHttpHandler:46 - Received on 2524efdd:
2025-08-07T14:32:55.381793Z | 2025-08-07 14:32:55 DEBUG JerseyHttpHandler:76 - Got HttpContent on 2524efdd
2025-08-07T14:32:55.382643Z | 2025-08-07 14:32:55 DEBUG ChunkedInputStream:248 - StreamID: ef12344c-4288-41b2-bd16-3a48141fad5f - Content #1 Received: EmptyLastHttpContent
2025-08-07T14:32:55.383995Z | 2025-08-07 14:32:55 DEBUG ChunkedInputStream:262 - StreamID: ef12344c-4288-41b2-bd16-3a48141fad5f - Last content received
2025-08-07T14:32:55.385181Z | 2025-08-07 14:32:55 DEBUG JerseyHttpHandler:92 - Got LastHttpContent on 2524efdd
2025-08-07T14:32:55.387424Z | 2025-08-07 14:32:55 DEBUG ChannelTracker:115 - localhost:42675: Channel got inactive: 2524efdd
2025-08-07T14:32:55.388586Z | 2025-08-07 14:32:55 DEBUG ServerRequestTracker:203 - SUCCESS: localhost:42675 [12] GET http://localhost:42675/process/monitor/starvation: 200 (0.008s)
2025-08-07T14:32:55.390468Z | 2025-08-07 14:32:55 DEBUG ContainerRequestProcessor:95 - StreamID: ef12344c-4288-41b2-bd16-3a48141fad5f - Closing ChunkedInputStream for channel: 2524efdd, Thread: netty://localhost:42675/worker-6, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@55eb5d4
2025-08-07T14:32:55.393034Z | 2025-08-07 14:32:55 DEBUG ChunkedInputStream:297 - StreamID: ef12344c-4288-41b2-bd16-3a48141fad5f - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.JerseyHttpHandler.removeProcessor(JerseyHttpHandler.java:122) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:305) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <-
2025-08-07T14:32:55.401598Z | 2025-08-07 14:32:55 DEBUG ChunkedInputStream:298 - StreamID: ef12344c-4288-41b2-bd16-3a48141fad5f - Thread netty://localhost:42675/worker-6 starting close at 1754577175401
2025-08-07T14:32:55.403208Z | 2025-08-07 14:32:55 DEBUG ChunkedInputStream:303 - StreamID: ef12344c-4288-41b2-bd16-3a48141fad5f - Closing stream as end reached
2025-08-07T14:32:55.404486Z | 2025-08-07 14:32:55 DEBUG MaxConnectionHandler:102 - Moving connection from busy to idle: 2524efdd
2025-08-07T14:32:55.405524Z | 2025-08-07 14:32:55 DEBUG ContainerRequestProcessor:318 - Calling closeChunkedInputStream() from writeLast finally block for channel: 2524efdd
2025-08-07T14:32:55.406937Z | 2025-08-07 14:32:55 DEBUG ContainerRequestProcessor:95 - StreamID: ef12344c-4288-41b2-bd16-3a48141fad5f - Closing ChunkedInputStream for channel: 2524efdd, Thread: netty://localhost:42675/worker-6, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@55eb5d4
2025-08-07T14:32:55.409551Z | 2025-08-07 14:32:55 DEBUG ChunkedInputStream:297 - StreamID: ef12344c-4288-41b2-bd16-3a48141fad5f - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:320) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <- io.netty.channel.nio.NioEventLoop.run(NioEventLoop.java:566) <-
2025-08-07T14:32:55.418254Z | 2025-08-07 14:32:55 DEBUG ChunkedInputStream:298 - StreamID: ef12344c-4288-41b2-bd16-3a48141fad5f - Thread netty://localhost:42675/worker-6 starting close at 1754577175418
2025-08-07T14:32:55.420198Z | 2025-08-07 14:32:55 DEBUG ChunkedInputStream:303 - StreamID: ef12344c-4288-41b2-bd16-3a48141fad5f - Closing stream as end reached
2025-08-07T14:32:58.360118Z | 2025-08-07 14:32:58 DEBUG ChunkedInputStream:318 - StreamID: d2789275-9bb2-4ddb-948c-e328451dc955 - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3117ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:32:58.376298Z | 2025-08-07 14:32:58 DEBUG ChunkedInputStream:318 - StreamID: d2789275-9bb2-4ddb-948c-e328451dc955 - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3134ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:32:58.404559Z | 2025-08-07 14:32:58 DEBUG ChunkedInputStream:318 - StreamID: ef12344c-4288-41b2-bd16-3a48141fad5f - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3024ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:32:58.421776Z | 2025-08-07 14:32:58 DEBUG ChunkedInputStream:318 - StreamID: ef12344c-4288-41b2-bd16-3a48141fad5f - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3041ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:33:04.590167Z | 2025-08-07 14:33:04 WARN  DatabaseWriter:203 - Batch 14 partially failed: 43/100 records successful
2025-08-07T14:33:25.431657Z | 2025-08-07 14:33:25 DEBUG JerseyHttpHandler:101 - Got event for channel '2524efdd' : IdleStateEvent(ALL_IDLE, first)
2025-08-07T14:33:25.432864Z | 2025-08-07 14:33:25 DEBUG JerseyHttpHandler:107 - Closing an idle connection after event: IdleStateEvent(ALL_IDLE, first) on channel: 2524efdd
2025-08-07T14:33:25.434304Z | 2025-08-07 14:33:25 DEBUG ChannelTracker:150 - localhost:42675: Channel closed: 2524efdd
2025-08-07T14:33:25.435515Z | 2025-08-07 14:33:25 DEBUG ConnectionCounter:28 - Connections-- (2 -> 1) : 2524efdd
2025-08-07T14:33:25.436422Z | 2025-08-07 14:33:25 DEBUG MaxConnectionHandler:86 - Removing connection: 2524efdd
2025-08-07T14:33:25.569129Z | 2025-08-07 14:33:25 WARN  DatabaseWriter:203 - Batch 15 partially failed: 31/100 records successful
2025-08-07T14:33:50.790246Z | 2025-08-07 14:33:50 WARN  DatabaseWriter:203 - Batch 16 partially failed: 8/100 records successful
2025-08-07T14:34:11.087465Z | 2025-08-07 14:34:11 WARN  DatabaseWriter:203 - Batch 17 partially failed: 37/100 records successful
2025-08-07T14:34:37.009594Z | 2025-08-07 14:34:37 WARN  DatabaseWriter:203 - Batch 18 partially failed: 7/100 records successful
2025-08-07T14:35:00.503196Z | 2025-08-07 14:35:00 WARN  DatabaseWriter:203 - Batch 19 partially failed: 28/100 records successful
2025-08-07T14:35:25.573405Z | 2025-08-07 14:35:25 WARN  DatabaseWriter:203 - Batch 20 partially failed: 15/100 records successful
2025-08-07T14:35:25.834413Z | 2025-08-07 14:35:25 DEBUG DatabaseWriter:157 - Committed batch 20 (every 10 batches)
2025-08-07T14:35:51.437508Z | 2025-08-07 14:35:51 WARN  DatabaseWriter:203 - Batch 21 partially failed: 14/100 records successful
2025-08-07T14:36:16.578416Z | 2025-08-07 14:36:16 WARN  DatabaseWriter:203 - Batch 22 partially failed: 16/100 records successful
2025-08-07T14:36:40.581640Z | 2025-08-07 14:36:40 WARN  DatabaseWriter:203 - Batch 23 partially failed: 26/100 records successful
2025-08-07T14:37:06.961557Z | 2025-08-07 14:37:06 WARN  DatabaseWriter:203 - Batch 24 partially failed: 10/100 records successful
2025-08-07T14:37:31.389466Z | 2025-08-07 14:37:31 WARN  DatabaseWriter:203 - Batch 25 partially failed: 15/100 records successful
2025-08-07T14:37:51.238900Z | 2025-08-07 14:37:51 WARN  DatabaseWriter:203 - Batch 26 partially failed: 38/100 records successful
2025-08-07T14:37:55.696590Z | 2025-08-07 14:37:55 DEBUG ChannelTracker:45 - localhost:42675: Channel opened: 384da480
2025-08-07T14:37:55.697568Z | 2025-08-07 14:37:55 DEBUG JaxrsHttpChannelInitializer:48 - Init channel: 384da480
2025-08-07T14:37:55.699184Z | 2025-08-07 14:37:55 DEBUG ConnectionCounter:21 - Connections++ (1 -> 2) : 384da480
2025-08-07T14:37:55.700023Z | 2025-08-07 14:37:55 DEBUG MaxConnectionHandler:49 - Adding connection: 384da480
2025-08-07T14:37:55.704495Z | 2025-08-07 14:37:55 DEBUG JerseyHttpHandler:46 - Received on 384da480: DefaultHttpRequest
2025-08-07T14:37:55.705430Z | 2025-08-07 14:37:55 DEBUG JerseyHttpHandler:48 - Got HttpRequest on 384da480
2025-08-07T14:37:55.706411Z | 2025-08-07 14:37:55 DEBUG ChannelTracker:85 - localhost:42675: Channel got active: 384da480
2025-08-07T14:37:55.707340Z | 2025-08-07 14:37:55 DEBUG MaxConnectionHandler:94 - Moving connection from idle to busy: 384da480
2025-08-07T14:37:55.709083Z | 2025-08-07 14:37:55 DEBUG JerseyHttpHandler:46 - Received on 384da480:
2025-08-07T14:37:55.709817Z | 2025-08-07 14:37:55 DEBUG JerseyHttpHandler:76 - Got HttpContent on 384da480
2025-08-07T14:37:55.710619Z | 2025-08-07 14:37:55 DEBUG ChunkedInputStream:248 - StreamID: 0a745425-c223-402a-a709-8e8358535423 - Content #1 Received: EmptyLastHttpContent
2025-08-07T14:37:55.712007Z | 2025-08-07 14:37:55 DEBUG ChunkedInputStream:262 - StreamID: 0a745425-c223-402a-a709-8e8358535423 - Last content received
2025-08-07T14:37:55.756080Z | 2025-08-07 14:37:55 DEBUG JerseyHttpHandler:92 - Got LastHttpContent on 384da480
2025-08-07T14:37:55.758390Z | 2025-08-07 14:37:55 DEBUG ChannelTracker:115 - localhost:42675: Channel got inactive: 384da480
2025-08-07T14:37:55.759459Z | 2025-08-07 14:37:55 DEBUG ServerRequestTracker:203 - SUCCESS: localhost:42675 [13] GET http://localhost:42675/process/monitor/high/memory: 200 (0.051s)
2025-08-07T14:37:55.761021Z | 2025-08-07 14:37:55 DEBUG ContainerRequestProcessor:95 - StreamID: 0a745425-c223-402a-a709-8e8358535423 - Closing ChunkedInputStream for channel: 384da480, Thread: netty://localhost:42675/worker-7, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@15b45c2b
2025-08-07T14:37:55.763548Z | 2025-08-07 14:37:55 DEBUG ChunkedInputStream:297 - StreamID: 0a745425-c223-402a-a709-8e8358535423 - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.JerseyHttpHandler.removeProcessor(JerseyHttpHandler.java:122) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:305) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <-
2025-08-07T14:37:55.772086Z | 2025-08-07 14:37:55 DEBUG ChunkedInputStream:298 - StreamID: 0a745425-c223-402a-a709-8e8358535423 - Thread netty://localhost:42675/worker-7 starting close at 1754577475772
2025-08-07T14:37:55.773697Z | 2025-08-07 14:37:55 DEBUG ChunkedInputStream:303 - StreamID: 0a745425-c223-402a-a709-8e8358535423 - Closing stream as end reached
2025-08-07T14:37:55.774971Z | 2025-08-07 14:37:55 DEBUG MaxConnectionHandler:102 - Moving connection from busy to idle: 384da480
2025-08-07T14:37:55.776024Z | 2025-08-07 14:37:55 DEBUG ContainerRequestProcessor:318 - Calling closeChunkedInputStream() from writeLast finally block for channel: 384da480
2025-08-07T14:37:55.777378Z | 2025-08-07 14:37:55 DEBUG ContainerRequestProcessor:95 - StreamID: 0a745425-c223-402a-a709-8e8358535423 - Closing ChunkedInputStream for channel: 384da480, Thread: netty://localhost:42675/worker-7, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@15b45c2b
2025-08-07T14:37:55.779866Z | 2025-08-07 14:37:55 DEBUG ChunkedInputStream:297 - StreamID: 0a745425-c223-402a-a709-8e8358535423 - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:320) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <- io.netty.channel.nio.NioEventLoop.run(NioEventLoop.java:566) <-
2025-08-07T14:37:55.788095Z | 2025-08-07 14:37:55 DEBUG ChunkedInputStream:298 - StreamID: 0a745425-c223-402a-a709-8e8358535423 - Thread netty://localhost:42675/worker-7 starting close at 1754577475788
2025-08-07T14:37:55.789703Z | 2025-08-07 14:37:55 DEBUG ChunkedInputStream:303 - StreamID: 0a745425-c223-402a-a709-8e8358535423 - Closing stream as end reached
2025-08-07T14:37:55.791545Z | 2025-08-07 14:37:55 DEBUG JerseyHttpHandler:46 - Received on 384da480: DefaultHttpRequest
2025-08-07T14:37:55.792426Z | 2025-08-07 14:37:55 DEBUG JerseyHttpHandler:48 - Got HttpRequest on 384da480
2025-08-07T14:37:55.793200Z | 2025-08-07 14:37:55 DEBUG ChannelTracker:85 - localhost:42675: Channel got active: 384da480
2025-08-07T14:37:55.794104Z | 2025-08-07 14:37:55 DEBUG MaxConnectionHandler:94 - Moving connection from idle to busy: 384da480
2025-08-07T14:37:55.795474Z | 2025-08-07 14:37:55 DEBUG JerseyHttpHandler:46 - Received on 384da480:
2025-08-07T14:37:55.796273Z | 2025-08-07 14:37:55 DEBUG JerseyHttpHandler:76 - Got HttpContent on 384da480
2025-08-07T14:37:55.797062Z | 2025-08-07 14:37:55 DEBUG ChunkedInputStream:248 - StreamID: c2639922-d5c0-498c-b2d8-18f4bf7320fe - Content #1 Received: EmptyLastHttpContent
2025-08-07T14:37:55.798396Z | 2025-08-07 14:37:55 DEBUG ChunkedInputStream:262 - StreamID: c2639922-d5c0-498c-b2d8-18f4bf7320fe - Last content received
2025-08-07T14:37:55.799551Z | 2025-08-07 14:37:55 DEBUG JerseyHttpHandler:92 - Got LastHttpContent on 384da480
2025-08-07T14:37:55.801518Z | 2025-08-07 14:37:55 DEBUG ChannelTracker:115 - localhost:42675: Channel got inactive: 384da480
2025-08-07T14:37:55.802662Z | 2025-08-07 14:37:55 DEBUG ServerRequestTracker:203 - SUCCESS: localhost:42675 [14] GET http://localhost:42675/process/monitor/starvation: 200 (0.007s)
2025-08-07T14:37:55.804247Z | 2025-08-07 14:37:55 DEBUG ContainerRequestProcessor:95 - StreamID: c2639922-d5c0-498c-b2d8-18f4bf7320fe - Closing ChunkedInputStream for channel: 384da480, Thread: netty://localhost:42675/worker-7, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@6d35a5df
2025-08-07T14:37:55.807259Z | 2025-08-07 14:37:55 DEBUG ChunkedInputStream:297 - StreamID: c2639922-d5c0-498c-b2d8-18f4bf7320fe - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.JerseyHttpHandler.removeProcessor(JerseyHttpHandler.java:122) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:305) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <-
2025-08-07T14:37:55.817579Z | 2025-08-07 14:37:55 DEBUG ChunkedInputStream:298 - StreamID: c2639922-d5c0-498c-b2d8-18f4bf7320fe - Thread netty://localhost:42675/worker-7 starting close at 1754577475817
2025-08-07T14:37:55.819197Z | 2025-08-07 14:37:55 DEBUG ChunkedInputStream:303 - StreamID: c2639922-d5c0-498c-b2d8-18f4bf7320fe - Closing stream as end reached
2025-08-07T14:37:55.820460Z | 2025-08-07 14:37:55 DEBUG MaxConnectionHandler:102 - Moving connection from busy to idle: 384da480
2025-08-07T14:37:55.821492Z | 2025-08-07 14:37:55 DEBUG ContainerRequestProcessor:318 - Calling closeChunkedInputStream() from writeLast finally block for channel: 384da480
2025-08-07T14:37:55.822842Z | 2025-08-07 14:37:55 DEBUG ContainerRequestProcessor:95 - StreamID: c2639922-d5c0-498c-b2d8-18f4bf7320fe - Closing ChunkedInputStream for channel: 384da480, Thread: netty://localhost:42675/worker-7, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@6d35a5df
2025-08-07T14:37:55.825392Z | 2025-08-07 14:37:55 DEBUG ChunkedInputStream:297 - StreamID: c2639922-d5c0-498c-b2d8-18f4bf7320fe - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:320) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <- io.netty.channel.nio.NioEventLoop.run(NioEventLoop.java:566) <-
2025-08-07T14:37:55.834304Z | 2025-08-07 14:37:55 DEBUG ChunkedInputStream:298 - StreamID: c2639922-d5c0-498c-b2d8-18f4bf7320fe - Thread netty://localhost:42675/worker-7 starting close at 1754577475834
2025-08-07T14:37:55.835968Z | 2025-08-07 14:37:55 DEBUG ChunkedInputStream:303 - StreamID: c2639922-d5c0-498c-b2d8-18f4bf7320fe - Closing stream as end reached
2025-08-07T14:37:58.775197Z | 2025-08-07 14:37:58 DEBUG ChunkedInputStream:318 - StreamID: 0a745425-c223-402a-a709-8e8358535423 - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3067ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:37:58.791167Z | 2025-08-07 14:37:58 DEBUG ChunkedInputStream:318 - StreamID: 0a745425-c223-402a-a709-8e8358535423 - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3083ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:37:58.820670Z | 2025-08-07 14:37:58 DEBUG ChunkedInputStream:318 - StreamID: c2639922-d5c0-498c-b2d8-18f4bf7320fe - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3025ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:37:58.837430Z | 2025-08-07 14:37:58 DEBUG ChunkedInputStream:318 - StreamID: c2639922-d5c0-498c-b2d8-18f4bf7320fe - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3042ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:38:17.284988Z | 2025-08-07 14:38:17 WARN  DatabaseWriter:203 - Batch 27 partially failed: 2/100 records successful
2025-08-07T14:38:25.848316Z | 2025-08-07 14:38:25 DEBUG JerseyHttpHandler:101 - Got event for channel '384da480' : IdleStateEvent(ALL_IDLE, first)
2025-08-07T14:38:25.849509Z | 2025-08-07 14:38:25 DEBUG JerseyHttpHandler:107 - Closing an idle connection after event: IdleStateEvent(ALL_IDLE, first) on channel: 384da480
2025-08-07T14:38:25.850923Z | 2025-08-07 14:38:25 DEBUG ChannelTracker:150 - localhost:42675: Channel closed: 384da480
2025-08-07T14:38:25.852194Z | 2025-08-07 14:38:25 DEBUG ConnectionCounter:28 - Connections-- (2 -> 1) : 384da480
2025-08-07T14:38:25.853054Z | 2025-08-07 14:38:25 DEBUG MaxConnectionHandler:86 - Removing connection: 384da480
2025-08-07T14:38:41.129744Z | 2025-08-07 14:38:41 WARN  DatabaseWriter:203 - Batch 28 partially failed: 20/100 records successful
2025-08-07T14:39:02.215658Z | 2025-08-07 14:39:02 WARN  DatabaseWriter:203 - Batch 29 partially failed: 31/100 records successful
2025-08-07T14:39:26.206752Z | 2025-08-07 14:39:26 WARN  DatabaseWriter:203 - Batch 30 partially failed: 22/100 records successful
2025-08-07T14:39:26.489463Z | 2025-08-07 14:39:26 DEBUG DatabaseWriter:157 - Committed batch 30 (every 10 batches)
2025-08-07T14:39:50.406448Z | 2025-08-07 14:39:50 WARN  DatabaseWriter:203 - Batch 31 partially failed: 28/100 records successful
2025-08-07T14:40:16.644544Z | 2025-08-07 14:40:16 WARN  DatabaseWriter:203 - Batch 32 partially failed: 0/100 records successful
2025-08-07T14:40:33.888447Z | 2025-08-07 14:40:33 DEBUG ChannelTracker:45 - localhost:42675: Channel opened: 7f501ee1
2025-08-07T14:40:33.889394Z | 2025-08-07 14:40:33 DEBUG JaxrsHttpChannelInitializer:48 - Init channel: 7f501ee1
2025-08-07T14:40:33.890937Z | 2025-08-07 14:40:33 DEBUG ConnectionCounter:21 - Connections++ (1 -> 2) : 7f501ee1
2025-08-07T14:40:33.891788Z | 2025-08-07 14:40:33 DEBUG MaxConnectionHandler:49 - Adding connection: 7f501ee1
2025-08-07T14:40:33.896290Z | 2025-08-07 14:40:33 DEBUG JerseyHttpHandler:46 - Received on 7f501ee1: DefaultHttpRequest
2025-08-07T14:40:33.897248Z | 2025-08-07 14:40:33 DEBUG JerseyHttpHandler:48 - Got HttpRequest on 7f501ee1
2025-08-07T14:40:33.898018Z | 2025-08-07 14:40:33 DEBUG ChannelTracker:85 - localhost:42675: Channel got active: 7f501ee1
2025-08-07T14:40:33.898941Z | 2025-08-07 14:40:33 DEBUG MaxConnectionHandler:94 - Moving connection from idle to busy: 7f501ee1
2025-08-07T14:40:33.900664Z | 2025-08-07 14:40:33 DEBUG JerseyHttpHandler:46 - Received on 7f501ee1:
2025-08-07T14:40:33.901421Z | 2025-08-07 14:40:33 DEBUG JerseyHttpHandler:76 - Got HttpContent on 7f501ee1
2025-08-07T14:40:33.902203Z | 2025-08-07 14:40:33 DEBUG ChunkedInputStream:248 - StreamID: 3975d723-1cdb-4e0d-ad6b-209e6960e69e - Content #1 Received: EmptyLastHttpContent
2025-08-07T14:40:33.903591Z | 2025-08-07 14:40:33 DEBUG ChunkedInputStream:262 - StreamID: 3975d723-1cdb-4e0d-ad6b-209e6960e69e - Last content received
2025-08-07T14:40:33.904781Z | 2025-08-07 14:40:33 DEBUG JerseyHttpHandler:92 - Got LastHttpContent on 7f501ee1
2025-08-07T14:40:34.046163Z | 2025-08-07 14:40:34 DEBUG ChannelTracker:115 - localhost:42675: Channel got inactive: 7f501ee1
2025-08-07T14:40:34.047257Z | 2025-08-07 14:40:34 DEBUG ServerRequestTracker:203 - SUCCESS: localhost:42675 [15] GET http://localhost:42675/process/monitor/stats: 200 (0.147s)
2025-08-07T14:40:34.048799Z | 2025-08-07 14:40:34 DEBUG ContainerRequestProcessor:95 - StreamID: 3975d723-1cdb-4e0d-ad6b-209e6960e69e - Closing ChunkedInputStream for channel: 7f501ee1, Thread: netty://localhost:42675/worker-8, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@6c41670e
2025-08-07T14:40:34.051395Z | 2025-08-07 14:40:34 DEBUG ChunkedInputStream:297 - StreamID: 3975d723-1cdb-4e0d-ad6b-209e6960e69e - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.JerseyHttpHandler.removeProcessor(JerseyHttpHandler.java:122) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:305) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <-
2025-08-07T14:40:34.060042Z | 2025-08-07 14:40:34 DEBUG ChunkedInputStream:298 - StreamID: 3975d723-1cdb-4e0d-ad6b-209e6960e69e - Thread netty://localhost:42675/worker-8 starting close at 1754577634059
2025-08-07T14:40:34.061736Z | 2025-08-07 14:40:34 DEBUG ChunkedInputStream:303 - StreamID: 3975d723-1cdb-4e0d-ad6b-209e6960e69e - Closing stream as end reached
2025-08-07T14:40:34.063091Z | 2025-08-07 14:40:34 DEBUG MaxConnectionHandler:102 - Moving connection from busy to idle: 7f501ee1
2025-08-07T14:40:34.064247Z | 2025-08-07 14:40:34 DEBUG ContainerRequestProcessor:318 - Calling closeChunkedInputStream() from writeLast finally block for channel: 7f501ee1
2025-08-07T14:40:34.065715Z | 2025-08-07 14:40:34 DEBUG ContainerRequestProcessor:95 - StreamID: 3975d723-1cdb-4e0d-ad6b-209e6960e69e - Closing ChunkedInputStream for channel: 7f501ee1, Thread: netty://localhost:42675/worker-8, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@6c41670e
2025-08-07T14:40:34.068370Z | 2025-08-07 14:40:34 DEBUG ChunkedInputStream:297 - StreamID: 3975d723-1cdb-4e0d-ad6b-209e6960e69e - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:320) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <- io.netty.channel.nio.NioEventLoop.run(NioEventLoop.java:569) <-
2025-08-07T14:40:34.077661Z | 2025-08-07 14:40:34 DEBUG ChunkedInputStream:298 - StreamID: 3975d723-1cdb-4e0d-ad6b-209e6960e69e - Thread netty://localhost:42675/worker-8 starting close at 1754577634077
2025-08-07T14:40:34.079278Z | 2025-08-07 14:40:34 DEBUG ChunkedInputStream:303 - StreamID: 3975d723-1cdb-4e0d-ad6b-209e6960e69e - Closing stream as end reached
2025-08-07T14:40:37.063276Z | 2025-08-07 14:40:37 DEBUG ChunkedInputStream:318 - StreamID: 3975d723-1cdb-4e0d-ad6b-209e6960e69e - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3163ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:40:37.080712Z | 2025-08-07 14:40:37 DEBUG ChunkedInputStream:318 - StreamID: 3975d723-1cdb-4e0d-ad6b-209e6960e69e - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3180ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:40:42.656690Z | 2025-08-07 14:40:42 WARN  DatabaseWriter:203 - Batch 33 partially failed: 3/100 records successful
2025-08-07T14:41:04.085183Z | 2025-08-07 14:41:04 DEBUG JerseyHttpHandler:101 - Got event for channel '7f501ee1' : IdleStateEvent(ALL_IDLE, first)
2025-08-07T14:41:04.086433Z | 2025-08-07 14:41:04 DEBUG JerseyHttpHandler:107 - Closing an idle connection after event: IdleStateEvent(ALL_IDLE, first) on channel: 7f501ee1
2025-08-07T14:41:04.087827Z | 2025-08-07 14:41:04 DEBUG ChannelTracker:150 - localhost:42675: Channel closed: 7f501ee1
2025-08-07T14:41:04.089020Z | 2025-08-07 14:41:04 DEBUG ConnectionCounter:28 - Connections-- (2 -> 1) : 7f501ee1
2025-08-07T14:41:04.089844Z | 2025-08-07 14:41:04 DEBUG MaxConnectionHandler:86 - Removing connection: 7f501ee1
2025-08-07T14:41:08.033852Z | 2025-08-07 14:41:08 WARN  DatabaseWriter:203 - Batch 34 partially failed: 17/100 records successful
2025-08-07T14:41:25.164870Z | 2025-08-07 14:41:25 WARN  DatabaseWriter:203 - Batch 35 partially failed: 64/100 records successful
2025-08-07T14:41:42.533525Z | 2025-08-07 14:41:42 WARN  DatabaseWriter:203 - Batch 36 partially failed: 64/100 records successful
2025-08-07T14:42:03.462033Z | 2025-08-07 14:42:03 WARN  DatabaseWriter:203 - Batch 37 partially failed: 42/100 records successful
2025-08-07T14:42:27.863137Z | 2025-08-07 14:42:27 WARN  DatabaseWriter:203 - Batch 38 partially failed: 12/100 records successful
2025-08-07T14:42:52.812339Z | 2025-08-07 14:42:52 WARN  DatabaseWriter:203 - Batch 39 partially failed: 21/100 records successful
2025-08-07T14:42:56.128093Z | 2025-08-07 14:42:56 DEBUG ChannelTracker:45 - localhost:42675: Channel opened: 68a13462
2025-08-07T14:42:56.129073Z | 2025-08-07 14:42:56 DEBUG JaxrsHttpChannelInitializer:48 - Init channel: 68a13462
2025-08-07T14:42:56.130591Z | 2025-08-07 14:42:56 DEBUG ConnectionCounter:21 - Connections++ (1 -> 2) : 68a13462
2025-08-07T14:42:56.131415Z | 2025-08-07 14:42:56 DEBUG MaxConnectionHandler:49 - Adding connection: 68a13462
2025-08-07T14:42:56.135800Z | 2025-08-07 14:42:56 DEBUG JerseyHttpHandler:46 - Received on 68a13462: DefaultHttpRequest
2025-08-07T14:42:56.136712Z | 2025-08-07 14:42:56 DEBUG JerseyHttpHandler:48 - Got HttpRequest on 68a13462
2025-08-07T14:42:56.137487Z | 2025-08-07 14:42:56 DEBUG ChannelTracker:85 - localhost:42675: Channel got active: 68a13462
2025-08-07T14:42:56.138424Z | 2025-08-07 14:42:56 DEBUG MaxConnectionHandler:94 - Moving connection from idle to busy: 68a13462
2025-08-07T14:42:56.140042Z | 2025-08-07 14:42:56 DEBUG JerseyHttpHandler:46 - Received on 68a13462:
2025-08-07T14:42:56.140768Z | 2025-08-07 14:42:56 DEBUG JerseyHttpHandler:76 - Got HttpContent on 68a13462
2025-08-07T14:42:56.141574Z | 2025-08-07 14:42:56 DEBUG ChunkedInputStream:248 - StreamID: 40c6ab69-509f-4565-a477-abc6c0c10406 - Content #1 Received: EmptyLastHttpContent
2025-08-07T14:42:56.142928Z | 2025-08-07 14:42:56 DEBUG ChunkedInputStream:262 - StreamID: 40c6ab69-509f-4565-a477-abc6c0c10406 - Last content received
2025-08-07T14:42:56.183224Z | 2025-08-07 14:42:56 DEBUG JerseyHttpHandler:92 - Got LastHttpContent on 68a13462
2025-08-07T14:42:56.185382Z | 2025-08-07 14:42:56 DEBUG ChannelTracker:115 - localhost:42675: Channel got inactive: 68a13462
2025-08-07T14:42:56.186523Z | 2025-08-07 14:42:56 DEBUG ServerRequestTracker:203 - SUCCESS: localhost:42675 [16] GET http://localhost:42675/process/monitor/high/memory: 200 (0.047s)
2025-08-07T14:42:56.188080Z | 2025-08-07 14:42:56 DEBUG ContainerRequestProcessor:95 - StreamID: 40c6ab69-509f-4565-a477-abc6c0c10406 - Closing ChunkedInputStream for channel: 68a13462, Thread: netty://localhost:42675/worker-9, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@4784a03d
2025-08-07T14:42:56.190609Z | 2025-08-07 14:42:56 DEBUG ChunkedInputStream:297 - StreamID: 40c6ab69-509f-4565-a477-abc6c0c10406 - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.JerseyHttpHandler.removeProcessor(JerseyHttpHandler.java:122) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:305) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <-
2025-08-07T14:42:56.199413Z | 2025-08-07 14:42:56 DEBUG ChunkedInputStream:298 - StreamID: 40c6ab69-509f-4565-a477-abc6c0c10406 - Thread netty://localhost:42675/worker-9 starting close at 1754577776199
2025-08-07T14:42:56.201012Z | 2025-08-07 14:42:56 DEBUG ChunkedInputStream:303 - StreamID: 40c6ab69-509f-4565-a477-abc6c0c10406 - Closing stream as end reached
2025-08-07T14:42:56.202295Z | 2025-08-07 14:42:56 DEBUG MaxConnectionHandler:102 - Moving connection from busy to idle: 68a13462
2025-08-07T14:42:56.203376Z | 2025-08-07 14:42:56 DEBUG ContainerRequestProcessor:318 - Calling closeChunkedInputStream() from writeLast finally block for channel: 68a13462
2025-08-07T14:42:56.204737Z | 2025-08-07 14:42:56 DEBUG ContainerRequestProcessor:95 - StreamID: 40c6ab69-509f-4565-a477-abc6c0c10406 - Closing ChunkedInputStream for channel: 68a13462, Thread: netty://localhost:42675/worker-9, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@4784a03d
2025-08-07T14:42:56.207375Z | 2025-08-07 14:42:56 DEBUG ChunkedInputStream:297 - StreamID: 40c6ab69-509f-4565-a477-abc6c0c10406 - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:320) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <- io.netty.channel.nio.NioEventLoop.run(NioEventLoop.java:566) <-
2025-08-07T14:42:56.215534Z | 2025-08-07 14:42:56 DEBUG ChunkedInputStream:298 - StreamID: 40c6ab69-509f-4565-a477-abc6c0c10406 - Thread netty://localhost:42675/worker-9 starting close at 1754577776215
2025-08-07T14:42:56.217155Z | 2025-08-07 14:42:56 DEBUG ChunkedInputStream:303 - StreamID: 40c6ab69-509f-4565-a477-abc6c0c10406 - Closing stream as end reached
2025-08-07T14:42:56.218924Z | 2025-08-07 14:42:56 DEBUG JerseyHttpHandler:46 - Received on 68a13462: DefaultHttpRequest
2025-08-07T14:42:56.219800Z | 2025-08-07 14:42:56 DEBUG JerseyHttpHandler:48 - Got HttpRequest on 68a13462
2025-08-07T14:42:56.220554Z | 2025-08-07 14:42:56 DEBUG ChannelTracker:85 - localhost:42675: Channel got active: 68a13462
2025-08-07T14:42:56.221470Z | 2025-08-07 14:42:56 DEBUG MaxConnectionHandler:94 - Moving connection from idle to busy: 68a13462
2025-08-07T14:42:56.222771Z | 2025-08-07 14:42:56 DEBUG JerseyHttpHandler:46 - Received on 68a13462:
2025-08-07T14:42:56.223493Z | 2025-08-07 14:42:56 DEBUG JerseyHttpHandler:76 - Got HttpContent on 68a13462
2025-08-07T14:42:56.224254Z | 2025-08-07 14:42:56 DEBUG ChunkedInputStream:248 - StreamID: 0798f5fb-d957-4b19-a27d-234608cc1b11 - Content #1 Received: EmptyLastHttpContent
2025-08-07T14:42:56.225669Z | 2025-08-07 14:42:56 DEBUG ChunkedInputStream:262 - StreamID: 0798f5fb-d957-4b19-a27d-234608cc1b11 - Last content received
2025-08-07T14:42:56.226830Z | 2025-08-07 14:42:56 DEBUG JerseyHttpHandler:92 - Got LastHttpContent on 68a13462
2025-08-07T14:42:56.228786Z | 2025-08-07 14:42:56 DEBUG ChannelTracker:115 - localhost:42675: Channel got inactive: 68a13462
2025-08-07T14:42:56.229950Z | 2025-08-07 14:42:56 DEBUG ServerRequestTracker:203 - SUCCESS: localhost:42675 [17] GET http://localhost:42675/process/monitor/starvation: 200 (0.007s)
2025-08-07T14:42:56.231619Z | 2025-08-07 14:42:56 DEBUG ContainerRequestProcessor:95 - StreamID: 0798f5fb-d957-4b19-a27d-234608cc1b11 - Closing ChunkedInputStream for channel: 68a13462, Thread: netty://localhost:42675/worker-9, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@3fd18f87
2025-08-07T14:42:56.234430Z | 2025-08-07 14:42:56 DEBUG ChunkedInputStream:297 - StreamID: 0798f5fb-d957-4b19-a27d-234608cc1b11 - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.JerseyHttpHandler.removeProcessor(JerseyHttpHandler.java:122) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:305) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <-
2025-08-07T14:42:56.242914Z | 2025-08-07 14:42:56 DEBUG ChunkedInputStream:298 - StreamID: 0798f5fb-d957-4b19-a27d-234608cc1b11 - Thread netty://localhost:42675/worker-9 starting close at 1754577776242
2025-08-07T14:42:56.244505Z | 2025-08-07 14:42:56 DEBUG ChunkedInputStream:303 - StreamID: 0798f5fb-d957-4b19-a27d-234608cc1b11 - Closing stream as end reached
2025-08-07T14:42:56.245796Z | 2025-08-07 14:42:56 DEBUG MaxConnectionHandler:102 - Moving connection from busy to idle: 68a13462
2025-08-07T14:42:56.246795Z | 2025-08-07 14:42:56 DEBUG ContainerRequestProcessor:318 - Calling closeChunkedInputStream() from writeLast finally block for channel: 68a13462
2025-08-07T14:42:56.248225Z | 2025-08-07 14:42:56 DEBUG ContainerRequestProcessor:95 - StreamID: 0798f5fb-d957-4b19-a27d-234608cc1b11 - Closing ChunkedInputStream for channel: 68a13462, Thread: netty://localhost:42675/worker-9, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@3fd18f87
2025-08-07T14:42:56.250901Z | 2025-08-07 14:42:56 DEBUG ChunkedInputStream:297 - StreamID: 0798f5fb-d957-4b19-a27d-234608cc1b11 - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:320) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <- io.netty.channel.nio.NioEventLoop.run(NioEventLoop.java:566) <-
2025-08-07T14:42:56.259543Z | 2025-08-07 14:42:56 DEBUG ChunkedInputStream:298 - StreamID: 0798f5fb-d957-4b19-a27d-234608cc1b11 - Thread netty://localhost:42675/worker-9 starting close at 1754577776259
2025-08-07T14:42:56.261213Z | 2025-08-07 14:42:56 DEBUG ChunkedInputStream:303 - StreamID: 0798f5fb-d957-4b19-a27d-234608cc1b11 - Closing stream as end reached
2025-08-07T14:42:59.202523Z | 2025-08-07 14:42:59 DEBUG ChunkedInputStream:318 - StreamID: 40c6ab69-509f-4565-a477-abc6c0c10406 - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3063ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:42:59.218614Z | 2025-08-07 14:42:59 DEBUG ChunkedInputStream:318 - StreamID: 40c6ab69-509f-4565-a477-abc6c0c10406 - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3079ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:42:59.245991Z | 2025-08-07 14:42:59 DEBUG ChunkedInputStream:318 - StreamID: 0798f5fb-d957-4b19-a27d-234608cc1b11 - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3023ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:42:59.262593Z | 2025-08-07 14:42:59 DEBUG ChunkedInputStream:318 - StreamID: 0798f5fb-d957-4b19-a27d-234608cc1b11 - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3040ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:43:18.157410Z | 2025-08-07 14:43:18 WARN  DatabaseWriter:203 - Batch 40 partially failed: 7/100 records successful
2025-08-07T14:43:18.419603Z | 2025-08-07 14:43:18 DEBUG DatabaseWriter:157 - Committed batch 40 (every 10 batches)
2025-08-07T14:43:26.275743Z | 2025-08-07 14:43:26 DEBUG JerseyHttpHandler:101 - Got event for channel '68a13462' : IdleStateEvent(ALL_IDLE, first)
2025-08-07T14:43:26.277053Z | 2025-08-07 14:43:26 DEBUG JerseyHttpHandler:107 - Closing an idle connection after event: IdleStateEvent(ALL_IDLE, first) on channel: 68a13462
2025-08-07T14:43:26.278503Z | 2025-08-07 14:43:26 DEBUG ChannelTracker:150 - localhost:42675: Channel closed: 68a13462
2025-08-07T14:43:26.279671Z | 2025-08-07 14:43:26 DEBUG ConnectionCounter:28 - Connections-- (2 -> 1) : 68a13462
2025-08-07T14:43:26.280545Z | 2025-08-07 14:43:26 DEBUG MaxConnectionHandler:86 - Removing connection: 68a13462
2025-08-07T14:43:44.003701Z | 2025-08-07 14:43:44 WARN  DatabaseWriter:203 - Batch 41 partially failed: 9/100 records successful
2025-08-07T14:44:09.788462Z | 2025-08-07 14:44:09 WARN  DatabaseWriter:203 - Batch 42 partially failed: 3/100 records successful
2025-08-07T14:44:35.816787Z | 2025-08-07 14:44:35 WARN  DatabaseWriter:203 - Batch 43 partially failed: 2/100 records successful
2025-08-07T14:45:03.009671Z | 2025-08-07 14:45:03 WARN  DatabaseWriter:203 - Batch 44 partially failed: 2/100 records successful
2025-08-07T14:45:29.188349Z | 2025-08-07 14:45:29 WARN  DatabaseWriter:203 - Batch 45 partially failed: 0/100 records successful
2025-08-07T14:45:55.835377Z | 2025-08-07 14:45:55 WARN  DatabaseWriter:203 - Batch 46 partially failed: 1/100 records successful
2025-08-07T14:46:21.894149Z | 2025-08-07 14:46:21 WARN  DatabaseWriter:203 - Batch 47 partially failed: 0/100 records successful
2025-08-07T14:46:45.383047Z | 2025-08-07 14:46:45 WARN  DatabaseWriter:203 - Batch 48 partially failed: 0/90 records successful
2025-08-07T14:46:45.643144Z | 2025-08-07 14:46:45 INFO  DatabaseWriter:73 - Final commit completed
2025-08-07T14:46:45.908271Z | 2025-08-07 14:46:45 INFO  DatabaseWriter:94 - Data write completed: LoadResult{result='Partial', message='Partially loaded 896 of 4790 records (3894 failed) (Load ID: LOAD_1754576858782_0129ac25)', totalRecords=4790, successfulRecords=896, failedRecords=0, loadIdentifier='LOAD_1754576858782_0129ac25'}
2025-08-07T14:46:45.916204Z | 2025-08-07 14:46:45 DEBUG ChannelTracker:115 - localhost:42675: Channel got inactive: 7ad2bbfc
2025-08-07T14:46:45.926663Z | 2025-08-07 14:46:45 DEBUG ServerRequestTracker:186 - TOO LONG: localhost:42675 [8] POST http://localhost:42675/ws_55e9de3e-610c-4bdd-b840-0e8307926ad7/invoker/INV_888b0f7b-85d7-41c5-bb04-42a82c60f615/request/extensionResponse/catalog/localDomainRequest_6d4d6ce2-e61e-4fe4-84cd-e8488f279f6d: 200 (1147.206s)
2025-08-07T14:46:45.932110Z | 2025-08-07 14:46:45 DEBUG ContainerRequestProcessor:95 - StreamID: 15fb0e54-a985-4c09-816a-2bfdfd86c556 - Closing ChunkedInputStream for channel: 7ad2bbfc, Thread: netty://localhost:42675/worker-1, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@767cca81
2025-08-07T14:46:45.934938Z | 2025-08-07 14:46:45 DEBUG ChunkedInputStream:297 - StreamID: 15fb0e54-a985-4c09-816a-2bfdfd86c556 - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.JerseyHttpHandler.removeProcessor(JerseyHttpHandler.java:122) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:305) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <-
2025-08-07T14:46:45.944201Z | 2025-08-07 14:46:45 DEBUG ChunkedInputStream:298 - StreamID: 15fb0e54-a985-4c09-816a-2bfdfd86c556 - Thread netty://localhost:42675/worker-1 starting close at 1754578005944
2025-08-07T14:46:45.946191Z | 2025-08-07 14:46:45 DEBUG ChunkedInputStream:310 - StreamID: 15fb0e54-a985-4c09-816a-2bfdfd86c556 - Stream closed, skipping close
2025-08-07T14:46:45.947487Z | 2025-08-07 14:46:45 DEBUG MaxConnectionHandler:102 - Moving connection from busy to idle: 7ad2bbfc
2025-08-07T14:46:45.948731Z | 2025-08-07 14:46:45 DEBUG ContainerRequestProcessor:318 - Calling closeChunkedInputStream() from writeLast finally block for channel: 7ad2bbfc
2025-08-07T14:46:45.950400Z | 2025-08-07 14:46:45 DEBUG ContainerRequestProcessor:95 - StreamID: 15fb0e54-a985-4c09-816a-2bfdfd86c556 - Closing ChunkedInputStream for channel: 7ad2bbfc, Thread: netty://localhost:42675/worker-1, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@767cca81
2025-08-07T14:46:45.953140Z | 2025-08-07 14:46:45 DEBUG ChunkedInputStream:297 - StreamID: 15fb0e54-a985-4c09-816a-2bfdfd86c556 - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:320) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <- io.netty.channel.nio.NioEventLoop.run(NioEventLoop.java:569) <-
2025-08-07T14:46:45.961983Z | 2025-08-07 14:46:45 DEBUG ChunkedInputStream:298 - StreamID: 15fb0e54-a985-4c09-816a-2bfdfd86c556 - Thread netty://localhost:42675/worker-1 starting close at 1754578005961
2025-08-07T14:46:45.963702Z | 2025-08-07 14:46:45 DEBUG ChunkedInputStream:310 - StreamID: 15fb0e54-a985-4c09-816a-2bfdfd86c556 - Stream closed, skipping close
2025-08-07T14:47:15.975907Z | 2025-08-07 14:47:15 DEBUG JerseyHttpHandler:101 - Got event for channel '7ad2bbfc' : IdleStateEvent(ALL_IDLE, first)
2025-08-07T14:47:15.977121Z | 2025-08-07 14:47:15 DEBUG JerseyHttpHandler:107 - Closing an idle connection after event: IdleStateEvent(ALL_IDLE, first) on channel: 7ad2bbfc
2025-08-07T14:47:15.978531Z | 2025-08-07 14:47:15 DEBUG ChannelTracker:150 - localhost:42675: Channel closed: 7ad2bbfc
2025-08-07T14:47:15.979724Z | 2025-08-07 14:47:15 DEBUG ConnectionCounter:28 - Connections-- (1 -> 0) : 7ad2bbfc
2025-08-07T14:47:15.980541Z | 2025-08-07 14:47:15 DEBUG MaxConnectionHandler:86 - Removing connection: 7ad2bbfc
2025-08-07T14:47:56.551307Z | 2025-08-07 14:47:56 DEBUG ChannelTracker:45 - localhost:42675: Channel opened: 8dadf30e
2025-08-07T14:47:56.552232Z | 2025-08-07 14:47:56 DEBUG JaxrsHttpChannelInitializer:48 - Init channel: 8dadf30e
2025-08-07T14:47:56.553915Z | 2025-08-07 14:47:56 DEBUG ConnectionCounter:21 - Connections++ (0 -> 1) : 8dadf30e
2025-08-07T14:47:56.554740Z | 2025-08-07 14:47:56 DEBUG MaxConnectionHandler:49 - Adding connection: 8dadf30e
2025-08-07T14:47:56.559087Z | 2025-08-07 14:47:56 DEBUG JerseyHttpHandler:46 - Received on 8dadf30e: DefaultHttpRequest
2025-08-07T14:47:56.560Z | 2025-08-07 14:47:56 DEBUG JerseyHttpHandler:48 - Got HttpRequest on 8dadf30e
2025-08-07T14:47:56.560791Z | 2025-08-07 14:47:56 DEBUG ChannelTracker:85 - localhost:42675: Channel got active: 8dadf30e
2025-08-07T14:47:56.561728Z | 2025-08-07 14:47:56 DEBUG MaxConnectionHandler:94 - Moving connection from idle to busy: 8dadf30e
2025-08-07T14:47:56.563423Z | 2025-08-07 14:47:56 DEBUG JerseyHttpHandler:46 - Received on 8dadf30e:
2025-08-07T14:47:56.564180Z | 2025-08-07 14:47:56 DEBUG JerseyHttpHandler:76 - Got HttpContent on 8dadf30e
2025-08-07T14:47:56.565003Z | 2025-08-07 14:47:56 DEBUG ChunkedInputStream:248 - StreamID: 833d4a70-cf23-43b3-9b44-e17f51506f83 - Content #1 Received: EmptyLastHttpContent
2025-08-07T14:47:56.566450Z | 2025-08-07 14:47:56 DEBUG ChunkedInputStream:262 - StreamID: 833d4a70-cf23-43b3-9b44-e17f51506f83 - Last content received
2025-08-07T14:47:56.615383Z | 2025-08-07 14:47:56 DEBUG JerseyHttpHandler:92 - Got LastHttpContent on 8dadf30e
2025-08-07T14:47:56.618194Z | 2025-08-07 14:47:56 DEBUG ChannelTracker:115 - localhost:42675: Channel got inactive: 8dadf30e
2025-08-07T14:47:56.619592Z | 2025-08-07 14:47:56 DEBUG ServerRequestTracker:203 - SUCCESS: localhost:42675 [18] GET http://localhost:42675/process/monitor/high/memory: 200 (0.056s)
2025-08-07T14:47:56.621547Z | 2025-08-07 14:47:56 DEBUG ContainerRequestProcessor:95 - StreamID: 833d4a70-cf23-43b3-9b44-e17f51506f83 - Closing ChunkedInputStream for channel: 8dadf30e, Thread: netty://localhost:42675/worker-10, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@4a3e8aec
2025-08-07T14:47:56.624833Z | 2025-08-07 14:47:56 DEBUG ChunkedInputStream:297 - StreamID: 833d4a70-cf23-43b3-9b44-e17f51506f83 - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.JerseyHttpHandler.removeProcessor(JerseyHttpHandler.java:122) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:305) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <-
2025-08-07T14:47:56.635865Z | 2025-08-07 14:47:56 DEBUG ChunkedInputStream:298 - StreamID: 833d4a70-cf23-43b3-9b44-e17f51506f83 - Thread netty://localhost:42675/worker-10 starting close at 1754578076635
2025-08-07T14:47:56.637977Z | 2025-08-07 14:47:56 DEBUG ChunkedInputStream:303 - StreamID: 833d4a70-cf23-43b3-9b44-e17f51506f83 - Closing stream as end reached
2025-08-07T14:47:56.639639Z | 2025-08-07 14:47:56 DEBUG MaxConnectionHandler:102 - Moving connection from busy to idle: 8dadf30e
2025-08-07T14:47:56.640966Z | 2025-08-07 14:47:56 DEBUG ContainerRequestProcessor:318 - Calling closeChunkedInputStream() from writeLast finally block for channel: 8dadf30e
2025-08-07T14:47:56.642716Z | 2025-08-07 14:47:56 DEBUG ContainerRequestProcessor:95 - StreamID: 833d4a70-cf23-43b3-9b44-e17f51506f83 - Closing ChunkedInputStream for channel: 8dadf30e, Thread: netty://localhost:42675/worker-10, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@4a3e8aec
2025-08-07T14:47:56.646029Z | 2025-08-07 14:47:56 DEBUG ChunkedInputStream:297 - StreamID: 833d4a70-cf23-43b3-9b44-e17f51506f83 - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:320) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <- io.netty.channel.nio.NioEventLoop.run(NioEventLoop.java:566) <-
2025-08-07T14:47:56.656846Z | 2025-08-07 14:47:56 DEBUG ChunkedInputStream:298 - StreamID: 833d4a70-cf23-43b3-9b44-e17f51506f83 - Thread netty://localhost:42675/worker-10 starting close at 1754578076656
2025-08-07T14:47:56.660289Z | 2025-08-07 14:47:56 DEBUG ChunkedInputStream:303 - StreamID: 833d4a70-cf23-43b3-9b44-e17f51506f83 - Closing stream as end reached
2025-08-07T14:47:56.662188Z | 2025-08-07 14:47:56 DEBUG JerseyHttpHandler:46 - Received on 8dadf30e: DefaultHttpRequest
2025-08-07T14:47:56.663090Z | 2025-08-07 14:47:56 DEBUG JerseyHttpHandler:48 - Got HttpRequest on 8dadf30e
2025-08-07T14:47:56.663866Z | 2025-08-07 14:47:56 DEBUG ChannelTracker:85 - localhost:42675: Channel got active: 8dadf30e
2025-08-07T14:47:56.664779Z | 2025-08-07 14:47:56 DEBUG MaxConnectionHandler:94 - Moving connection from idle to busy: 8dadf30e
2025-08-07T14:47:56.666375Z | 2025-08-07 14:47:56 DEBUG JerseyHttpHandler:46 - Received on 8dadf30e:
2025-08-07T14:47:56.667096Z | 2025-08-07 14:47:56 DEBUG JerseyHttpHandler:76 - Got HttpContent on 8dadf30e
2025-08-07T14:47:56.667889Z | 2025-08-07 14:47:56 DEBUG ChunkedInputStream:248 - StreamID: 864debbd-0061-4168-95b2-87c5c6f544d5 - Content #1 Received: EmptyLastHttpContent
2025-08-07T14:47:56.669254Z | 2025-08-07 14:47:56 DEBUG ChunkedInputStream:262 - StreamID: 864debbd-0061-4168-95b2-87c5c6f544d5 - Last content received
2025-08-07T14:47:56.670425Z | 2025-08-07 14:47:56 DEBUG JerseyHttpHandler:92 - Got LastHttpContent on 8dadf30e
2025-08-07T14:47:56.672290Z | 2025-08-07 14:47:56 DEBUG ChannelTracker:115 - localhost:42675: Channel got inactive: 8dadf30e
2025-08-07T14:47:56.673385Z | 2025-08-07 14:47:56 DEBUG ServerRequestTracker:203 - SUCCESS: localhost:42675 [19] GET http://localhost:42675/process/monitor/starvation: 200 (0.007s)
2025-08-07T14:47:56.674924Z | 2025-08-07 14:47:56 DEBUG ContainerRequestProcessor:95 - StreamID: 864debbd-0061-4168-95b2-87c5c6f544d5 - Closing ChunkedInputStream for channel: 8dadf30e, Thread: netty://localhost:42675/worker-10, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@3257d8b1
2025-08-07T14:47:56.677575Z | 2025-08-07 14:47:56 DEBUG ChunkedInputStream:297 - StreamID: 864debbd-0061-4168-95b2-87c5c6f544d5 - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.JerseyHttpHandler.removeProcessor(JerseyHttpHandler.java:122) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:305) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <-
2025-08-07T14:47:56.686242Z | 2025-08-07 14:47:56 DEBUG ChunkedInputStream:298 - StreamID: 864debbd-0061-4168-95b2-87c5c6f544d5 - Thread netty://localhost:42675/worker-10 starting close at 1754578076686
2025-08-07T14:47:56.687857Z | 2025-08-07 14:47:56 DEBUG ChunkedInputStream:303 - StreamID: 864debbd-0061-4168-95b2-87c5c6f544d5 - Closing stream as end reached
2025-08-07T14:47:56.689121Z | 2025-08-07 14:47:56 DEBUG MaxConnectionHandler:102 - Moving connection from busy to idle: 8dadf30e
2025-08-07T14:47:56.690122Z | 2025-08-07 14:47:56 DEBUG ContainerRequestProcessor:318 - Calling closeChunkedInputStream() from writeLast finally block for channel: 8dadf30e
2025-08-07T14:47:56.691457Z | 2025-08-07 14:47:56 DEBUG ContainerRequestProcessor:95 - StreamID: 864debbd-0061-4168-95b2-87c5c6f544d5 - Closing ChunkedInputStream for channel: 8dadf30e, Thread: netty://localhost:42675/worker-10, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@3257d8b1
2025-08-07T14:47:56.693970Z | 2025-08-07 14:47:56 DEBUG ChunkedInputStream:297 - StreamID: 864debbd-0061-4168-95b2-87c5c6f544d5 - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:320) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <- io.netty.channel.nio.NioEventLoop.run(NioEventLoop.java:566) <-
2025-08-07T14:47:56.702288Z | 2025-08-07 14:47:56 DEBUG ChunkedInputStream:298 - StreamID: 864debbd-0061-4168-95b2-87c5c6f544d5 - Thread netty://localhost:42675/worker-10 starting close at 1754578076702
2025-08-07T14:47:56.703936Z | 2025-08-07 14:47:56 DEBUG ChunkedInputStream:303 - StreamID: 864debbd-0061-4168-95b2-87c5c6f544d5 - Closing stream as end reached
2025-08-07T14:47:59.639802Z | 2025-08-07 14:47:59 DEBUG ChunkedInputStream:318 - StreamID: 833d4a70-cf23-43b3-9b44-e17f51506f83 - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3077ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:47:59.661674Z | 2025-08-07 14:47:59 DEBUG ChunkedInputStream:318 - StreamID: 833d4a70-cf23-43b3-9b44-e17f51506f83 - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3099ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:47:59.689324Z | 2025-08-07 14:47:59 DEBUG ChunkedInputStream:318 - StreamID: 864debbd-0061-4168-95b2-87c5c6f544d5 - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3023ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:47:59.705442Z | 2025-08-07 14:47:59 DEBUG ChunkedInputStream:318 - StreamID: 864debbd-0061-4168-95b2-87c5c6f544d5 - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3039ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:48:26.703050Z | 2025-08-07 14:48:26 DEBUG JerseyHttpHandler:101 - Got event for channel '8dadf30e' : IdleStateEvent(ALL_IDLE, first)
2025-08-07T14:48:26.704531Z | 2025-08-07 14:48:26 DEBUG JerseyHttpHandler:107 - Closing an idle connection after event: IdleStateEvent(ALL_IDLE, first) on channel: 8dadf30e
2025-08-07T14:48:26.705992Z | 2025-08-07 14:48:26 DEBUG ChannelTracker:150 - localhost:42675: Channel closed: 8dadf30e
2025-08-07T14:48:26.707135Z | 2025-08-07 14:48:26 DEBUG ConnectionCounter:28 - Connections-- (1 -> 0) : 8dadf30e
2025-08-07T14:48:26.707947Z | 2025-08-07 14:48:26 DEBUG MaxConnectionHandler:86 - Removing connection: 8dadf30e
2025-08-07T14:49:32.918751Z | 2025-08-07 14:49:32 DEBUG ChannelTracker:45 - localhost:42675: Channel opened: 1345e7d4
2025-08-07T14:49:32.919723Z | 2025-08-07 14:49:32 DEBUG JaxrsHttpChannelInitializer:48 - Init channel: 1345e7d4
2025-08-07T14:49:32.921409Z | 2025-08-07 14:49:32 DEBUG ConnectionCounter:21 - Connections++ (0 -> 1) : 1345e7d4
2025-08-07T14:49:32.922288Z | 2025-08-07 14:49:32 DEBUG MaxConnectionHandler:49 - Adding connection: 1345e7d4
2025-08-07T14:49:32.927074Z | 2025-08-07 14:49:32 DEBUG JerseyHttpHandler:46 - Received on 1345e7d4: DefaultHttpRequest
2025-08-07T14:49:32.928076Z | 2025-08-07 14:49:32 DEBUG JerseyHttpHandler:48 - Got HttpRequest on 1345e7d4
2025-08-07T14:49:32.928856Z | 2025-08-07 14:49:32 DEBUG ChannelTracker:85 - localhost:42675: Channel got active: 1345e7d4
2025-08-07T14:49:32.929776Z | 2025-08-07 14:49:32 DEBUG MaxConnectionHandler:94 - Moving connection from idle to busy: 1345e7d4
2025-08-07T14:49:32.931488Z | 2025-08-07 14:49:32 DEBUG JerseyHttpHandler:46 - Received on 1345e7d4:
2025-08-07T14:49:32.932229Z | 2025-08-07 14:49:32 DEBUG JerseyHttpHandler:76 - Got HttpContent on 1345e7d4
2025-08-07T14:49:32.933032Z | 2025-08-07 14:49:32 DEBUG ChunkedInputStream:248 - StreamID: 0303e24b-a03c-4296-9f6d-4050631c98f8 - Content #1 Received: EmptyLastHttpContent
2025-08-07T14:49:32.934406Z | 2025-08-07 14:49:32 DEBUG ChunkedInputStream:262 - StreamID: 0303e24b-a03c-4296-9f6d-4050631c98f8 - Last content received
2025-08-07T14:49:32.935594Z | 2025-08-07 14:49:32 DEBUG JerseyHttpHandler:92 - Got LastHttpContent on 1345e7d4
2025-08-07T14:49:33.061257Z | 2025-08-07 14:49:33 DEBUG ChannelTracker:115 - localhost:42675: Channel got inactive: 1345e7d4
2025-08-07T14:49:33.062386Z | 2025-08-07 14:49:33 DEBUG ServerRequestTracker:203 - SUCCESS: localhost:42675 [20] GET http://localhost:42675/process/monitor/stats: 200 (0.131s)
2025-08-07T14:49:33.063947Z | 2025-08-07 14:49:33 DEBUG ContainerRequestProcessor:95 - StreamID: 0303e24b-a03c-4296-9f6d-4050631c98f8 - Closing ChunkedInputStream for channel: 1345e7d4, Thread: netty://localhost:42675/worker-11, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@662a16dc
2025-08-07T14:49:33.066673Z | 2025-08-07 14:49:33 DEBUG ChunkedInputStream:297 - StreamID: 0303e24b-a03c-4296-9f6d-4050631c98f8 - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.JerseyHttpHandler.removeProcessor(JerseyHttpHandler.java:122) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:305) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <-
2025-08-07T14:49:33.075418Z | 2025-08-07 14:49:33 DEBUG ChunkedInputStream:298 - StreamID: 0303e24b-a03c-4296-9f6d-4050631c98f8 - Thread netty://localhost:42675/worker-11 starting close at 1754578173075
2025-08-07T14:49:33.077266Z | 2025-08-07 14:49:33 DEBUG ChunkedInputStream:303 - StreamID: 0303e24b-a03c-4296-9f6d-4050631c98f8 - Closing stream as end reached
2025-08-07T14:49:33.078581Z | 2025-08-07 14:49:33 DEBUG MaxConnectionHandler:102 - Moving connection from busy to idle: 1345e7d4
2025-08-07T14:49:33.079613Z | 2025-08-07 14:49:33 DEBUG ContainerRequestProcessor:318 - Calling closeChunkedInputStream() from writeLast finally block for channel: 1345e7d4
2025-08-07T14:49:33.081004Z | 2025-08-07 14:49:33 DEBUG ContainerRequestProcessor:95 - StreamID: 0303e24b-a03c-4296-9f6d-4050631c98f8 - Closing ChunkedInputStream for channel: 1345e7d4, Thread: netty://localhost:42675/worker-11, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@662a16dc
2025-08-07T14:49:33.083564Z | 2025-08-07 14:49:33 DEBUG ChunkedInputStream:297 - StreamID: 0303e24b-a03c-4296-9f6d-4050631c98f8 - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:320) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <- io.netty.channel.nio.NioEventLoop.run(NioEventLoop.java:569) <-
2025-08-07T14:49:33.091957Z | 2025-08-07 14:49:33 DEBUG ChunkedInputStream:298 - StreamID: 0303e24b-a03c-4296-9f6d-4050631c98f8 - Thread netty://localhost:42675/worker-11 starting close at 1754578173091
2025-08-07T14:49:33.093695Z | 2025-08-07 14:49:33 DEBUG ChunkedInputStream:303 - StreamID: 0303e24b-a03c-4296-9f6d-4050631c98f8 - Closing stream as end reached
2025-08-07T14:49:36.078707Z | 2025-08-07 14:49:36 DEBUG ChunkedInputStream:318 - StreamID: 0303e24b-a03c-4296-9f6d-4050631c98f8 - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3148ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:49:36.095030Z | 2025-08-07 14:49:36 DEBUG ChunkedInputStream:318 - StreamID: 0303e24b-a03c-4296-9f6d-4050631c98f8 - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3164ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:50:03.110249Z | 2025-08-07 14:50:03 DEBUG JerseyHttpHandler:101 - Got event for channel '1345e7d4' : IdleStateEvent(ALL_IDLE, first)
2025-08-07T14:50:03.111434Z | 2025-08-07 14:50:03 DEBUG JerseyHttpHandler:107 - Closing an idle connection after event: IdleStateEvent(ALL_IDLE, first) on channel: 1345e7d4
2025-08-07T14:50:03.112881Z | 2025-08-07 14:50:03 DEBUG ChannelTracker:150 - localhost:42675: Channel closed: 1345e7d4
2025-08-07T14:50:03.114073Z | 2025-08-07 14:50:03 DEBUG ConnectionCounter:28 - Connections-- (1 -> 0) : 1345e7d4
2025-08-07T14:50:03.114904Z | 2025-08-07 14:50:03 DEBUG MaxConnectionHandler:86 - Removing connection: 1345e7d4
2025-08-07T14:52:57.022714Z | 2025-08-07 14:52:57 DEBUG ChannelTracker:45 - localhost:42675: Channel opened: efe6a222
2025-08-07T14:52:57.023642Z | 2025-08-07 14:52:57 DEBUG JaxrsHttpChannelInitializer:48 - Init channel: efe6a222
2025-08-07T14:52:57.025180Z | 2025-08-07 14:52:57 DEBUG ConnectionCounter:21 - Connections++ (0 -> 1) : efe6a222
2025-08-07T14:52:57.026060Z | 2025-08-07 14:52:57 DEBUG MaxConnectionHandler:49 - Adding connection: efe6a222
2025-08-07T14:52:57.030479Z | 2025-08-07 14:52:57 DEBUG JerseyHttpHandler:46 - Received on efe6a222: DefaultHttpRequest
2025-08-07T14:52:57.031435Z | 2025-08-07 14:52:57 DEBUG JerseyHttpHandler:48 - Got HttpRequest on efe6a222
2025-08-07T14:52:57.032192Z | 2025-08-07 14:52:57 DEBUG ChannelTracker:85 - localhost:42675: Channel got active: efe6a222
2025-08-07T14:52:57.033122Z | 2025-08-07 14:52:57 DEBUG MaxConnectionHandler:94 - Moving connection from idle to busy: efe6a222
2025-08-07T14:52:57.034769Z | 2025-08-07 14:52:57 DEBUG JerseyHttpHandler:46 - Received on efe6a222:
2025-08-07T14:52:57.035497Z | 2025-08-07 14:52:57 DEBUG JerseyHttpHandler:76 - Got HttpContent on efe6a222
2025-08-07T14:52:57.087438Z | 2025-08-07 14:52:57 DEBUG ChunkedInputStream:248 - StreamID: 77ecbe91-99f0-474f-a8d0-902183e2dcd6 - Content #1 Received: EmptyLastHttpContent
2025-08-07T14:52:57.088857Z | 2025-08-07 14:52:57 DEBUG ChunkedInputStream:262 - StreamID: 77ecbe91-99f0-474f-a8d0-902183e2dcd6 - Last content received
2025-08-07T14:52:57.090044Z | 2025-08-07 14:52:57 DEBUG JerseyHttpHandler:92 - Got LastHttpContent on efe6a222
2025-08-07T14:52:57.092116Z | 2025-08-07 14:52:57 DEBUG ChannelTracker:115 - localhost:42675: Channel got inactive: efe6a222
2025-08-07T14:52:57.093191Z | 2025-08-07 14:52:57 DEBUG ServerRequestTracker:203 - SUCCESS: localhost:42675 [21] GET http://localhost:42675/process/monitor/high/memory: 200 (0.059s)
2025-08-07T14:52:57.094755Z | 2025-08-07 14:52:57 DEBUG ContainerRequestProcessor:95 - StreamID: 77ecbe91-99f0-474f-a8d0-902183e2dcd6 - Closing ChunkedInputStream for channel: efe6a222, Thread: netty://localhost:42675/worker-12, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@7ff1fb87
2025-08-07T14:52:57.097377Z | 2025-08-07 14:52:57 DEBUG ChunkedInputStream:297 - StreamID: 77ecbe91-99f0-474f-a8d0-902183e2dcd6 - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.JerseyHttpHandler.removeProcessor(JerseyHttpHandler.java:122) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:305) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <-
2025-08-07T14:52:57.105930Z | 2025-08-07 14:52:57 DEBUG ChunkedInputStream:298 - StreamID: 77ecbe91-99f0-474f-a8d0-902183e2dcd6 - Thread netty://localhost:42675/worker-12 starting close at 1754578377105
2025-08-07T14:52:57.107521Z | 2025-08-07 14:52:57 DEBUG ChunkedInputStream:303 - StreamID: 77ecbe91-99f0-474f-a8d0-902183e2dcd6 - Closing stream as end reached
2025-08-07T14:52:57.108784Z | 2025-08-07 14:52:57 DEBUG MaxConnectionHandler:102 - Moving connection from busy to idle: efe6a222
2025-08-07T14:52:57.109861Z | 2025-08-07 14:52:57 DEBUG ContainerRequestProcessor:318 - Calling closeChunkedInputStream() from writeLast finally block for channel: efe6a222
2025-08-07T14:52:57.111237Z | 2025-08-07 14:52:57 DEBUG ContainerRequestProcessor:95 - StreamID: 77ecbe91-99f0-474f-a8d0-902183e2dcd6 - Closing ChunkedInputStream for channel: efe6a222, Thread: netty://localhost:42675/worker-12, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@7ff1fb87
2025-08-07T14:52:57.113883Z | 2025-08-07 14:52:57 DEBUG ChunkedInputStream:297 - StreamID: 77ecbe91-99f0-474f-a8d0-902183e2dcd6 - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:320) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <- io.netty.channel.nio.NioEventLoop.run(NioEventLoop.java:566) <-
2025-08-07T14:52:57.122194Z | 2025-08-07 14:52:57 DEBUG ChunkedInputStream:298 - StreamID: 77ecbe91-99f0-474f-a8d0-902183e2dcd6 - Thread netty://localhost:42675/worker-12 starting close at 1754578377122
2025-08-07T14:52:57.123799Z | 2025-08-07 14:52:57 DEBUG ChunkedInputStream:303 - StreamID: 77ecbe91-99f0-474f-a8d0-902183e2dcd6 - Closing stream as end reached
2025-08-07T14:52:57.125558Z | 2025-08-07 14:52:57 DEBUG JerseyHttpHandler:46 - Received on efe6a222: DefaultHttpRequest
2025-08-07T14:52:57.126489Z | 2025-08-07 14:52:57 DEBUG JerseyHttpHandler:48 - Got HttpRequest on efe6a222
2025-08-07T14:52:57.127241Z | 2025-08-07 14:52:57 DEBUG ChannelTracker:85 - localhost:42675: Channel got active: efe6a222
2025-08-07T14:52:57.128145Z | 2025-08-07 14:52:57 DEBUG MaxConnectionHandler:94 - Moving connection from idle to busy: efe6a222
2025-08-07T14:52:57.129520Z | 2025-08-07 14:52:57 DEBUG JerseyHttpHandler:46 - Received on efe6a222:
2025-08-07T14:52:57.130231Z | 2025-08-07 14:52:57 DEBUG JerseyHttpHandler:76 - Got HttpContent on efe6a222
2025-08-07T14:52:57.131008Z | 2025-08-07 14:52:57 DEBUG ChunkedInputStream:248 - StreamID: 952b5157-3fd2-4fa9-8e6b-df0e68927433 - Content #1 Received: EmptyLastHttpContent
2025-08-07T14:52:57.132338Z | 2025-08-07 14:52:57 DEBUG ChunkedInputStream:262 - StreamID: 952b5157-3fd2-4fa9-8e6b-df0e68927433 - Last content received
2025-08-07T14:52:57.133509Z | 2025-08-07 14:52:57 DEBUG JerseyHttpHandler:92 - Got LastHttpContent on efe6a222
2025-08-07T14:52:57.135401Z | 2025-08-07 14:52:57 DEBUG ChannelTracker:115 - localhost:42675: Channel got inactive: efe6a222
2025-08-07T14:52:57.136526Z | 2025-08-07 14:52:57 DEBUG ServerRequestTracker:203 - SUCCESS: localhost:42675 [22] GET http://localhost:42675/process/monitor/starvation: 200 (0.007s)
2025-08-07T14:52:57.138380Z | 2025-08-07 14:52:57 DEBUG ContainerRequestProcessor:95 - StreamID: 952b5157-3fd2-4fa9-8e6b-df0e68927433 - Closing ChunkedInputStream for channel: efe6a222, Thread: netty://localhost:42675/worker-12, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@77d6a53
2025-08-07T14:52:57.140908Z | 2025-08-07 14:52:57 DEBUG ChunkedInputStream:297 - StreamID: 952b5157-3fd2-4fa9-8e6b-df0e68927433 - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.JerseyHttpHandler.removeProcessor(JerseyHttpHandler.java:122) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:305) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <-
2025-08-07T14:52:57.149417Z | 2025-08-07 14:52:57 DEBUG ChunkedInputStream:298 - StreamID: 952b5157-3fd2-4fa9-8e6b-df0e68927433 - Thread netty://localhost:42675/worker-12 starting close at 1754578377149
2025-08-07T14:52:57.151003Z | 2025-08-07 14:52:57 DEBUG ChunkedInputStream:303 - StreamID: 952b5157-3fd2-4fa9-8e6b-df0e68927433 - Closing stream as end reached
2025-08-07T14:52:57.152255Z | 2025-08-07 14:52:57 DEBUG MaxConnectionHandler:102 - Moving connection from busy to idle: efe6a222
2025-08-07T14:52:57.153256Z | 2025-08-07 14:52:57 DEBUG ContainerRequestProcessor:318 - Calling closeChunkedInputStream() from writeLast finally block for channel: efe6a222
2025-08-07T14:52:57.154592Z | 2025-08-07 14:52:57 DEBUG ContainerRequestProcessor:95 - StreamID: 952b5157-3fd2-4fa9-8e6b-df0e68927433 - Closing ChunkedInputStream for channel: efe6a222, Thread: netty://localhost:42675/worker-12, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@77d6a53
2025-08-07T14:52:57.157156Z | 2025-08-07 14:52:57 DEBUG ChunkedInputStream:297 - StreamID: 952b5157-3fd2-4fa9-8e6b-df0e68927433 - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:320) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <- io.netty.channel.nio.NioEventLoop.run(NioEventLoop.java:566) <-
2025-08-07T14:52:57.165285Z | 2025-08-07 14:52:57 DEBUG ChunkedInputStream:298 - StreamID: 952b5157-3fd2-4fa9-8e6b-df0e68927433 - Thread netty://localhost:42675/worker-12 starting close at 1754578377165
2025-08-07T14:52:57.166929Z | 2025-08-07 14:52:57 DEBUG ChunkedInputStream:303 - StreamID: 952b5157-3fd2-4fa9-8e6b-df0e68927433 - Closing stream as end reached
2025-08-07T14:53:00.108998Z | 2025-08-07 14:53:00 DEBUG ChunkedInputStream:318 - StreamID: 77ecbe91-99f0-474f-a8d0-902183e2dcd6 - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3074ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:53:00.125136Z | 2025-08-07 14:53:00 DEBUG ChunkedInputStream:318 - StreamID: 77ecbe91-99f0-474f-a8d0-902183e2dcd6 - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3091ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:53:00.152330Z | 2025-08-07 14:53:00 DEBUG ChunkedInputStream:318 - StreamID: 952b5157-3fd2-4fa9-8e6b-df0e68927433 - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3023ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:53:00.168246Z | 2025-08-07 14:53:00 DEBUG ChunkedInputStream:318 - StreamID: 952b5157-3fd2-4fa9-8e6b-df0e68927433 - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3039ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:53:27.175945Z | 2025-08-07 14:53:27 DEBUG JerseyHttpHandler:101 - Got event for channel 'efe6a222' : IdleStateEvent(ALL_IDLE, first)
2025-08-07T14:53:27.177131Z | 2025-08-07 14:53:27 DEBUG JerseyHttpHandler:107 - Closing an idle connection after event: IdleStateEvent(ALL_IDLE, first) on channel: efe6a222
2025-08-07T14:53:27.178507Z | 2025-08-07 14:53:27 DEBUG ChannelTracker:150 - localhost:42675: Channel closed: efe6a222
2025-08-07T14:53:27.179662Z | 2025-08-07 14:53:27 DEBUG ConnectionCounter:28 - Connections-- (1 -> 0) : efe6a222
2025-08-07T14:53:27.180475Z | 2025-08-07 14:53:27 DEBUG MaxConnectionHandler:86 - Removing connection: efe6a222
2025-08-07T14:57:57.474152Z | 2025-08-07 14:57:57 DEBUG ChannelTracker:45 - localhost:42675: Channel opened: 81b6a2fe
2025-08-07T14:57:57.475073Z | 2025-08-07 14:57:57 DEBUG JaxrsHttpChannelInitializer:48 - Init channel: 81b6a2fe
2025-08-07T14:57:57.476559Z | 2025-08-07 14:57:57 DEBUG ConnectionCounter:21 - Connections++ (0 -> 1) : 81b6a2fe
2025-08-07T14:57:57.477429Z | 2025-08-07 14:57:57 DEBUG MaxConnectionHandler:49 - Adding connection: 81b6a2fe
2025-08-07T14:57:57.478858Z | 2025-08-07 14:57:57 DEBUG JerseyHttpHandler:46 - Received on 81b6a2fe: DefaultHttpRequest
2025-08-07T14:57:57.479764Z | 2025-08-07 14:57:57 DEBUG JerseyHttpHandler:48 - Got HttpRequest on 81b6a2fe
2025-08-07T14:57:57.480517Z | 2025-08-07 14:57:57 DEBUG ChannelTracker:85 - localhost:42675: Channel got active: 81b6a2fe
2025-08-07T14:57:57.481499Z | 2025-08-07 14:57:57 DEBUG MaxConnectionHandler:94 - Moving connection from idle to busy: 81b6a2fe
2025-08-07T14:57:57.483056Z | 2025-08-07 14:57:57 DEBUG JerseyHttpHandler:46 - Received on 81b6a2fe:
2025-08-07T14:57:57.483781Z | 2025-08-07 14:57:57 DEBUG JerseyHttpHandler:76 - Got HttpContent on 81b6a2fe
2025-08-07T14:57:57.539798Z | 2025-08-07 14:57:57 DEBUG ChunkedInputStream:248 - StreamID: 274c1eca-4b76-44a9-86f2-cae4d46ff83e - Content #1 Received: EmptyLastHttpContent
2025-08-07T14:57:57.541185Z | 2025-08-07 14:57:57 DEBUG ChunkedInputStream:262 - StreamID: 274c1eca-4b76-44a9-86f2-cae4d46ff83e - Last content received
2025-08-07T14:57:57.542358Z | 2025-08-07 14:57:57 DEBUG JerseyHttpHandler:92 - Got LastHttpContent on 81b6a2fe
2025-08-07T14:57:57.544282Z | 2025-08-07 14:57:57 DEBUG ChannelTracker:115 - localhost:42675: Channel got inactive: 81b6a2fe
2025-08-07T14:57:57.545362Z | 2025-08-07 14:57:57 DEBUG ServerRequestTracker:203 - SUCCESS: localhost:42675 [23] GET http://localhost:42675/process/monitor/high/memory: 200 (0.063s)
2025-08-07T14:57:57.546978Z | 2025-08-07 14:57:57 DEBUG ContainerRequestProcessor:95 - StreamID: 274c1eca-4b76-44a9-86f2-cae4d46ff83e - Closing ChunkedInputStream for channel: 81b6a2fe, Thread: netty://localhost:42675/worker-13, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@1400f535
2025-08-07T14:57:57.549512Z | 2025-08-07 14:57:57 DEBUG ChunkedInputStream:297 - StreamID: 274c1eca-4b76-44a9-86f2-cae4d46ff83e - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.JerseyHttpHandler.removeProcessor(JerseyHttpHandler.java:122) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:305) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <-
2025-08-07T14:57:57.558047Z | 2025-08-07 14:57:57 DEBUG ChunkedInputStream:298 - StreamID: 274c1eca-4b76-44a9-86f2-cae4d46ff83e - Thread netty://localhost:42675/worker-13 starting close at 1754578677557
2025-08-07T14:57:57.559638Z | 2025-08-07 14:57:57 DEBUG ChunkedInputStream:303 - StreamID: 274c1eca-4b76-44a9-86f2-cae4d46ff83e - Closing stream as end reached
2025-08-07T14:57:57.560934Z | 2025-08-07 14:57:57 DEBUG MaxConnectionHandler:102 - Moving connection from busy to idle: 81b6a2fe
2025-08-07T14:57:57.561941Z | 2025-08-07 14:57:57 DEBUG ContainerRequestProcessor:318 - Calling closeChunkedInputStream() from writeLast finally block for channel: 81b6a2fe
2025-08-07T14:57:57.563275Z | 2025-08-07 14:57:57 DEBUG ContainerRequestProcessor:95 - StreamID: 274c1eca-4b76-44a9-86f2-cae4d46ff83e - Closing ChunkedInputStream for channel: 81b6a2fe, Thread: netty://localhost:42675/worker-13, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@1400f535
2025-08-07T14:57:57.565842Z | 2025-08-07 14:57:57 DEBUG ChunkedInputStream:297 - StreamID: 274c1eca-4b76-44a9-86f2-cae4d46ff83e - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:320) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <- io.netty.channel.nio.NioEventLoop.run(NioEventLoop.java:566) <-
2025-08-07T14:57:57.574064Z | 2025-08-07 14:57:57 DEBUG ChunkedInputStream:298 - StreamID: 274c1eca-4b76-44a9-86f2-cae4d46ff83e - Thread netty://localhost:42675/worker-13 starting close at 1754578677574
2025-08-07T14:57:57.575704Z | 2025-08-07 14:57:57 DEBUG ChunkedInputStream:303 - StreamID: 274c1eca-4b76-44a9-86f2-cae4d46ff83e - Closing stream as end reached
2025-08-07T14:57:57.577412Z | 2025-08-07 14:57:57 DEBUG JerseyHttpHandler:46 - Received on 81b6a2fe: DefaultHttpRequest
2025-08-07T14:57:57.578278Z | 2025-08-07 14:57:57 DEBUG JerseyHttpHandler:48 - Got HttpRequest on 81b6a2fe
2025-08-07T14:57:57.579022Z | 2025-08-07 14:57:57 DEBUG ChannelTracker:85 - localhost:42675: Channel got active: 81b6a2fe
2025-08-07T14:57:57.579916Z | 2025-08-07 14:57:57 DEBUG MaxConnectionHandler:94 - Moving connection from idle to busy: 81b6a2fe
2025-08-07T14:57:57.581326Z | 2025-08-07 14:57:57 DEBUG JerseyHttpHandler:46 - Received on 81b6a2fe:
2025-08-07T14:57:57.582062Z | 2025-08-07 14:57:57 DEBUG JerseyHttpHandler:76 - Got HttpContent on 81b6a2fe
2025-08-07T14:57:57.582821Z | 2025-08-07 14:57:57 DEBUG ChunkedInputStream:248 - StreamID: d368b41a-059b-4a37-bb0e-736d14a4d111 - Content #1 Received: EmptyLastHttpContent
2025-08-07T14:57:57.584144Z | 2025-08-07 14:57:57 DEBUG ChunkedInputStream:262 - StreamID: d368b41a-059b-4a37-bb0e-736d14a4d111 - Last content received
2025-08-07T14:57:57.585321Z | 2025-08-07 14:57:57 DEBUG JerseyHttpHandler:92 - Got LastHttpContent on 81b6a2fe
2025-08-07T14:57:57.587164Z | 2025-08-07 14:57:57 DEBUG ChannelTracker:115 - localhost:42675: Channel got inactive: 81b6a2fe
2025-08-07T14:57:57.588227Z | 2025-08-07 14:57:57 DEBUG ServerRequestTracker:203 - SUCCESS: localhost:42675 [24] GET http://localhost:42675/process/monitor/starvation: 200 (0.007s)
2025-08-07T14:57:57.589769Z | 2025-08-07 14:57:57 DEBUG ContainerRequestProcessor:95 - StreamID: d368b41a-059b-4a37-bb0e-736d14a4d111 - Closing ChunkedInputStream for channel: 81b6a2fe, Thread: netty://localhost:42675/worker-13, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@6c052857
2025-08-07T14:57:57.592299Z | 2025-08-07 14:57:57 DEBUG ChunkedInputStream:297 - StreamID: d368b41a-059b-4a37-bb0e-736d14a4d111 - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.JerseyHttpHandler.removeProcessor(JerseyHttpHandler.java:122) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:305) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <-
2025-08-07T14:57:57.600914Z | 2025-08-07 14:57:57 DEBUG ChunkedInputStream:298 - StreamID: d368b41a-059b-4a37-bb0e-736d14a4d111 - Thread netty://localhost:42675/worker-13 starting close at 1754578677600
2025-08-07T14:57:57.602556Z | 2025-08-07 14:57:57 DEBUG ChunkedInputStream:303 - StreamID: d368b41a-059b-4a37-bb0e-736d14a4d111 - Closing stream as end reached
2025-08-07T14:57:57.603801Z | 2025-08-07 14:57:57 DEBUG MaxConnectionHandler:102 - Moving connection from busy to idle: 81b6a2fe
2025-08-07T14:57:57.604796Z | 2025-08-07 14:57:57 DEBUG ContainerRequestProcessor:318 - Calling closeChunkedInputStream() from writeLast finally block for channel: 81b6a2fe
2025-08-07T14:57:57.606230Z | 2025-08-07 14:57:57 DEBUG ContainerRequestProcessor:95 - StreamID: d368b41a-059b-4a37-bb0e-736d14a4d111 - Closing ChunkedInputStream for channel: 81b6a2fe, Thread: netty://localhost:42675/worker-13, StreamState: com.kristasoft.common.io.ObservableInputImpl$State@6c052857
2025-08-07T14:57:57.608748Z | 2025-08-07 14:57:57 DEBUG ChunkedInputStream:297 - StreamID: d368b41a-059b-4a37-bb0e-736d14a4d111 - Close called from: com.kristasoft.jaxrs.netty.ChunkedInputStream.close(ChunkedInputStream.java:291) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.closeChunkedInputStream(ContainerRequestProcessor.java:98) <- com.kristasoft.jaxrs.netty.ContainerRequestProcessor.lambda$writeLast$4(ContainerRequestProcessor.java:320) <- io.netty.util.concurrent.PromiseTask.runTask(PromiseTask.java:98) <- io.netty.util.concurrent.PromiseTask.run(PromiseTask.java:106) <- io.netty.util.concurrent.AbstractEventExecutor.runTask(AbstractEventExecutor.java:173) <- io.netty.util.concurrent.AbstractEventExecutor.safeExecute(AbstractEventExecutor.java:166) <- io.netty.util.concurrent.SingleThreadEventExecutor.runAllTasks(SingleThreadEventExecutor.java:470) <- io.netty.channel.nio.NioEventLoop.run(NioEventLoop.java:566) <-
2025-08-07T14:57:57.617072Z | 2025-08-07 14:57:57 DEBUG ChunkedInputStream:298 - StreamID: d368b41a-059b-4a37-bb0e-736d14a4d111 - Thread netty://localhost:42675/worker-13 starting close at 1754578677616
2025-08-07T14:57:57.618707Z | 2025-08-07 14:57:57 DEBUG ChunkedInputStream:303 - StreamID: d368b41a-059b-4a37-bb0e-736d14a4d111 - Closing stream as end reached
2025-08-07T14:58:00.561162Z | 2025-08-07 14:58:00 DEBUG ChunkedInputStream:318 - StreamID: 274c1eca-4b76-44a9-86f2-cae4d46ff83e - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3078ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:58:00.577176Z | 2025-08-07 14:58:00 DEBUG ChunkedInputStream:318 - StreamID: 274c1eca-4b76-44a9-86f2-cae4d46ff83e - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3095ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:58:00.604007Z | 2025-08-07 14:58:00 DEBUG ChunkedInputStream:318 - StreamID: d368b41a-059b-4a37-bb0e-736d14a4d111 - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3022ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:58:00.620179Z | 2025-08-07 14:58:00 DEBUG ChunkedInputStream:318 - StreamID: d368b41a-059b-4a37-bb0e-736d14a4d111 - Closing stream -, Thread: pool-7-thread-1, Lifetime: 3039ms, ReadCount: 0, ContentCount: 1
2025-08-07T14:58:27.629138Z | 2025-08-07 14:58:27 DEBUG JerseyHttpHandler:101 - Got event for channel '81b6a2fe' : IdleStateEvent(ALL_IDLE, first)
2025-08-07T14:58:27.630660Z | 2025-08-07 14:58:27 DEBUG JerseyHttpHandler:107 - Closing an idle connection after event: IdleStateEvent(ALL_IDLE, first) on channel: 81b6a2fe
2025-08-07T14:58:27.632626Z | 2025-08-07 14:58:27 DEBUG ChannelTracker:150 - localhost:42675: Channel closed: 81b6a2fe
2025-08-07T14:58:27.634123Z | 2025-08-07 14:58:27 DEBUG ConnectionCounter:28 - Connections-- (1 -> 0) : 81b6a2fe
2025-08-07T14:58:27.635153Z | 2025-08-07 14:58:27 DEBUG MaxConnectionHandler:86 - Removing connection: 81b6a2fe
