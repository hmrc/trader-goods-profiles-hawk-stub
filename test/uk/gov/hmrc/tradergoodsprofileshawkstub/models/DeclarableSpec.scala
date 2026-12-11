/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.tradergoodsprofileshawkstub.models

import org.scalatest.freespec.AnyFreeSpec
import org.scalatest.matchers.must.Matchers
import play.api.libs.json._

class DeclarableSpec extends AnyFreeSpec with Matchers {

  private val expected: Seq[(Declarable, String)] = Seq(
    Declarable.ImmiReady    -> "IMMI Ready",
    Declarable.ImmiNotReady -> "Not ready for IMMI",
    Declarable.NotReady     -> "Not Ready For Use"
  )

  "Declarable" - {

    "must contain all expected values" in {
      Declarable.values.toSeq must contain theSameElementsAs expected.map(_._1)
    }

    expected.foreach { case (declarable, json) =>
      s"must write $declarable as \"$json\"" in {
        Json.toJson(declarable) mustBe JsString(json)
      }

      s"must read \"$json\" as $declarable" in {
        JsString(json).as[Declarable] mustBe declarable
      }
    }

    "must fail to read an unknown value" in {
      JsString("Unknown").validate[Declarable] mustBe a[JsError]
    }

    "must fail to read a non-string value" in {
      JsNumber(1).validate[Declarable] mustBe a[JsError]
    }
  }
}
