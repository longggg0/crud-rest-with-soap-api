<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:usr="http://example.com/users">
    <soapenv:Header/>
    <soapenv:Body>
        <usr:GetUserRequest>
            <usr:id>${id}</usr:id>
        </usr:GetUserRequest>
    </soapenv:Body>
</soapenv:Envelope>