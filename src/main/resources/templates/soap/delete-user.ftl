<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:usr="http://example.com/users">
    <soapenv:Header/>
    <soapenv:Body>
        <usr:DeleteUserRequest>
            <usr:id>${id}</usr:id>
        </usr:DeleteUserRequest>
    </soapenv:Body>
</soapenv:Envelope>