package org.ukiba.ko_pulumi.testkit

import scala.util.Using

/**
 * Runs `body`, then `finalizer` whether or not `body` threw: cats-effect's `guarantee`, with the finalizer first
 * so that `body` can be an indented block.
 * When both throw, `Using.resource` decides which exception is thrown and adds the other as suppressed:
 * the one from `body`, unless the one from `finalizer` is more severe, as an `InterruptedException` is.
 */
private[testkit] def guarantee[A](finalizer: => Unit)(body: => A): A =
  Using.resource(())(_ => body)(using _ => finalizer)
