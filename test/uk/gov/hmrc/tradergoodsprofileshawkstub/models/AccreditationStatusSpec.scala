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

class AccreditationStatusSpec extends AnyFreeSpec with Matchers {

  private val expected: Seq[(AccreditationStatus, String)] = Seq(
    AccreditationStatus.NotRequested         -> "Not Requested",
    AccreditationStatus.Requested            -> "Requested",
    AccreditationStatus.InProgress           -> "In progress",
    AccreditationStatus.InformationRequested -> "Information Requested",
    AccreditationStatus.Withdrawn            -> "Withdrawn",
    AccreditationStatus.Approved             -> "Approved",
    AccreditationStatus.Rejected             -> "Rejected"
  )

  "AccreditationStatus" - {

    "must contain all expected values" in {
      AccreditationStatus.values.toSeq must contain theSameElementsAs expected.map(_._1)
    }

    expected.foreach { case (status, json) =>
      s"must write $status as \"$json\"" in {
        Json.toJson(status) mustBe JsString(json)
      }

      s"must read \"$json\" as $status" in {
        JsString(json).as[AccreditationStatus] mustBe status
      }
    }

    "must fail to read an unknown value" in {
      JsString("Unknown").validate[AccreditationStatus] mustBe a[JsError]
    }

    "must fail to read a non-string value" in {
      JsNumber(1).validate[AccreditationStatus] mustBe a[JsError]
    }
  }
}
